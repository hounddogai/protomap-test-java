package com.acme.finance.regreport.attestation.target;

import java.util.List;
import java.util.Optional;

/** Keeps global attestation targets by code. */
public interface GlobalAttestationTargetStore {
    Optional<GlobalAttestationTarget> find(String code);

    void save(GlobalAttestationTarget item);

    boolean remove(String code);

    List<GlobalAttestationTarget> list();
}
