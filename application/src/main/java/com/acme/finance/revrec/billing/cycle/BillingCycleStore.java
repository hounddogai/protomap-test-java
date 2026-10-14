package com.acme.finance.revrec.billing.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps billing cycles by code. */
public interface BillingCycleStore {
    Optional<BillingCycle> find(String code);

    void save(BillingCycle item);

    boolean remove(String code);

    List<BillingCycle> list();
}
