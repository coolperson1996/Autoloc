# Fetch and cascade strategy
All associations are LAZY so related data is loaded only when needed.

| Association | Cascade | Reason |
|---|---|---|
| Contrat - Paiement | ALL + orphanRemoval | A payment cannot exist without its contract |
| Agence - Vehicule | None | Vehicles survive agency deletion |
| Agence - Employe | None | Employees have their own lifecycle |
| Vehicule - Equipement | None | Equipment is shared between vehicles |
| Client - Reservation | PERSIST | New reservations are saved with the client |
| Reservation - Vehicule | None | A reservation must not change the vehicle's lifecycle |
| Reservation - Contrat | ALL | The contract depends on its reservation |
| Vehicule - Maintenance | PERSIST | New maintenance records are saved with the vehicle |

Note: Hibernate may still load the inverse side of a one-to-one (Reservation.contrat) despite LAZY.
