package com.acme.finance.regreport.attestation.tier;

import java.util.List;
import java.util.Optional;

/** Keeps attestation tiers by code. */
public interface AttestationTierStore {
    Optional<AttestationTier> find(String code);

    void save(AttestationTier item);

    boolean remove(String code);

    List<AttestationTier> list();
}
