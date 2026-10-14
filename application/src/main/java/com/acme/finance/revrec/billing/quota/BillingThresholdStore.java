package com.acme.finance.revrec.billing.quota;

import java.util.List;
import java.util.Optional;

/** Keeps billing thresholds by code. */
public interface BillingThresholdStore {
    Optional<BillingThreshold> find(String code);

    void save(BillingThreshold item);

    boolean remove(String code);

    List<BillingThreshold> list();
}
