package com.acme.finance.taxops.taxreturn.profile;

import java.util.List;
import java.util.Optional;

/** Keeps global tax return ledgers by code. */
public interface GlobalTaxReturnLedgerStore {
    Optional<GlobalTaxReturnLedger> find(String code);

    void save(GlobalTaxReturnLedger item);

    boolean remove(String code);

    List<GlobalTaxReturnLedger> list();
}
