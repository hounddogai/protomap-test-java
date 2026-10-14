package com.acme.finance.regreport.attestation.group;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive attestation groups by code. */
public interface AdaptiveAttestationGroupStore {
    Optional<AdaptiveAttestationGroup> find(String code);

    void save(AdaptiveAttestationGroup item);

    boolean remove(String code);

    List<AdaptiveAttestationGroup> list();
}
