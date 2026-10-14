package com.acme.finance.revrec.billing.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps billing estimates by code. */
public interface BillingEstimateStore {
    Optional<BillingEstimate> find(String code);

    void save(BillingEstimate item);

    boolean remove(String code);

    List<BillingEstimate> list();
}
