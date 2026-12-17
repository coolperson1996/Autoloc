# Fetch and cascade strategy

All associations are LAZY, so related data is loaded only when needed.
`@ManyToOne` and `@OneToOne` are EAGER by default, so LAZY is set explicitly on
the owning side. `@OneToMany` and `@ManyToMany` are already LAZY by default.

| Association | Fetch | Cascade | Justification |
|---|---|---|---|
| Contrat → Paiement | LAZY | ALL + orphanRemoval | Payments are not needed on every contract read. A payment cannot exist without its contract, so it is saved and deleted with it. |
| Agence → Vehicule | LAZY | None | Reading an agency should not load its whole fleet. Vehicles survive agency deletion. |
| Agence → Employe | LAZY | None | The staff list is only needed on demand. Employees have their own lifecycle. |
| Vehicule ↔ Equipement | LAZY | None | Equipment lists are only needed for detail views. Equipment is shared, so deleting a vehicle must not delete it. |
| Client → Reservation | LAZY | PERSIST | Reservation history can grow large. New reservations are saved with the client, but deleting a client does not cascade to them. |
| Reservation → Vehicule | LAZY | None | Vehicle details are not always needed. A reservation must not change the vehicle's lifecycle. |
| Reservation ↔ Contrat | LAZY | ALL (on Reservation) | The contract is only needed on demand. It depends on its reservation, so operations on the reservation apply to it. |
| Vehicule → Maintenance | LAZY | PERSIST | Maintenance history is only needed on demand. New records are saved with the vehicle, but are not deleted by cascade. |

## Notes
- Hibernate may still load the inverse side of a one-to-one (`Reservation.contrat`) despite LAZY.
- Accessing a LAZY association after the persistence context has closed can throw
  `LazyInitializationException`. Use a fetch query or a DTO projection when the data is needed.