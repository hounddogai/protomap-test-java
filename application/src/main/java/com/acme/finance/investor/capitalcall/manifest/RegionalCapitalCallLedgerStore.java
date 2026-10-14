package com.acme.finance.investor.capitalcall.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps regional capital call ledgers by code. */
public interface RegionalCapitalCallLedgerStore {
    Optional<RegionalCapitalCallLedger> find(String code);

    void save(RegionalCapitalCallLedger item);

    boolean remove(String code);

    List<RegionalCapitalCallLedger> list();
}
