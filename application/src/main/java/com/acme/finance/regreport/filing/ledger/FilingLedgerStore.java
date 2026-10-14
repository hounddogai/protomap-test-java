package com.acme.finance.regreport.filing.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps filing ledgers by code. */
public interface FilingLedgerStore {
    Optional<FilingLedger> find(String code);

    void save(FilingLedger item);

    boolean remove(String code);

    List<FilingLedger> list();
}
