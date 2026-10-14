package com.acme.finance.spendctl.policybreach.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps primary policy breach ledgers by code. */
public interface PrimaryPolicyBreachLedgerStore {
    Optional<PrimaryPolicyBreachLedger> find(String code);

    void save(PrimaryPolicyBreachLedger item);

    boolean remove(String code);

    List<PrimaryPolicyBreachLedger> list();
}
