package com.acme.finance.closeops.accrual.accrualledger;

import java.util.List;
import java.util.Optional;

/** Keeps capped accrual ledgers by code. */
public interface CappedAccrualLedgerStore {
    Optional<CappedAccrualLedger> find(String code);

    void save(CappedAccrualLedger item);

    boolean remove(String code);

    List<CappedAccrualLedger> list();
}
