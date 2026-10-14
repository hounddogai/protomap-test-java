package com.acme.finance.regreport.attestation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps primary attestation targets by code. */
public interface PrimaryAttestationTargetStore {
    Optional<PrimaryAttestationTarget> find(String code);

    void save(PrimaryAttestationTarget item);

    boolean remove(String code);

    List<PrimaryAttestationTarget> list();
}
