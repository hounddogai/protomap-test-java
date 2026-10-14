package com.acme.finance.regreport.attestation.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps global attestation ledgers by code. */
public interface GlobalAttestationLedgerStore {
    Optional<GlobalAttestationLedger> find(String code);

    void save(GlobalAttestationLedger item);

    boolean remove(String code);

    List<GlobalAttestationLedger> list();
}
