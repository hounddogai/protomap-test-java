package com.acme.finance.regreport.attestation.slot;

import java.util.List;
import java.util.Optional;

/** Keeps attestation slots by code. */
public interface AttestationSlotStore {
    Optional<AttestationSlot> find(String code);

    void save(AttestationSlot item);

    boolean remove(String code);

    List<AttestationSlot> list();
}
