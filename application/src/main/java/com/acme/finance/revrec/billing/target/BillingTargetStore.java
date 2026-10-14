package com.acme.finance.revrec.billing.target;

import java.util.List;
import java.util.Optional;

/** Keeps billing targets by code. */
public interface BillingTargetStore {
    Optional<BillingTarget> find(String code);

    void save(BillingTarget item);

    boolean remove(String code);

    List<BillingTarget> list();
}
