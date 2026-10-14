package com.acme.finance.regreport.attestation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive attestation slots by code. */
public interface AdaptiveAttestationSlotStore {
    Optional<AdaptiveAttestationSlot> find(String code);

    void save(AdaptiveAttestationSlot item);

    boolean remove(String code);

    List<AdaptiveAttestationSlot> list();
}
