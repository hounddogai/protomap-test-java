package com.acme.finance.regreport.attestation.quota;

import java.util.List;
import java.util.Optional;

/** Keeps attestation records by code. */
public interface AttestationRecordStore {
    Optional<AttestationRecord> find(String code);

    void save(AttestationRecord item);

    boolean remove(String code);

    List<AttestationRecord> list();
}
