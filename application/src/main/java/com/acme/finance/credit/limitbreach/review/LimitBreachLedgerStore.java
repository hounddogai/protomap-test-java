package com.acme.finance.credit.limitbreach.review;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach ledgers by code. */
public interface LimitBreachLedgerStore {
    Optional<LimitBreachLedger> find(String code);

    void save(LimitBreachLedger item);

    boolean remove(String code);

    List<LimitBreachLedger> list();
}
