package fr.ece.autoloc.domain;

import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;

public enum RoleEmploye {
    AGENT, MANAGER;
    @ManyToOne(fetch = FetchType.LAZY)
    private Agence agence;

}
