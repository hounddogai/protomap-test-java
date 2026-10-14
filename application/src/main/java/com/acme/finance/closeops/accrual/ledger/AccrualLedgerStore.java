package com.acme.finance.closeops.accrual.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps accrual ledgers by code. */
public interface AccrualLedgerStore {
    Optional<AccrualLedger> find(String code);

    void save(AccrualLedger item);

    boolean remove(String code);

    List<AccrualLedger> list();
}
