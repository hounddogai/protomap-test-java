package com.acme.finance.regreport.attestation.target;

import java.util.List;
import java.util.Optional;

/** Keeps attestation entries by code. */
public interface AttestationEntryStore {
    Optional<AttestationEntry> find(String code);

    void save(AttestationEntry item);

    boolean remove(String code);

    List<AttestationEntry> list();
}
