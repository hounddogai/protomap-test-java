package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.List;
import java.util.Optional;

/** Keeps cash position ledgers by code. */
public interface CashPositionLedgerStore {
    Optional<CashPositionLedger> find(String code);

    void save(CashPositionLedger item);

    boolean remove(String code);

    List<CashPositionLedger> list();
}
