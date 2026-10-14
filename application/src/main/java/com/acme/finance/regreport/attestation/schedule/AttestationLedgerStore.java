package com.acme.finance.regreport.attestation.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps attestation ledgers by code. */
public interface AttestationLedgerStore {
    Optional<AttestationLedger> find(String code);

    void save(AttestationLedger item);

    boolean remove(String code);

    List<AttestationLedger> list();
}
