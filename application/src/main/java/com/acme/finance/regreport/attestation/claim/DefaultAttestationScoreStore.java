package com.acme.finance.regreport.attestation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps default attestation scores by code. */
public interface DefaultAttestationScoreStore {
    Optional<DefaultAttestationScore> find(String code);

    void save(DefaultAttestationScore item);

    boolean remove(String code);

    List<DefaultAttestationScore> list();
}
