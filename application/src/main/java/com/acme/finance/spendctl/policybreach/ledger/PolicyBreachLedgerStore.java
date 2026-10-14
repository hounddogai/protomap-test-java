package com.acme.finance.spendctl.policybreach.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach ledgers by code. */
public interface PolicyBreachLedgerStore {
    Optional<PolicyBreachLedger> find(String code);

    void save(PolicyBreachLedger item);

    boolean remove(String code);

    List<PolicyBreachLedger> list();
}
