package com.acme.finance.regreport.attestation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive attestation policies by code. */
public interface AdaptiveAttestationPolicyStore {
    Optional<AdaptiveAttestationPolicy> find(String code);

    void save(AdaptiveAttestationPolicy item);

    boolean remove(String code);

    List<AdaptiveAttestationPolicy> list();
}
