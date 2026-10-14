package com.acme.finance.revrec.billing.budget;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled billing thresholds by code. */
public interface ScheduledBillingThresholdStore {
    Optional<ScheduledBillingThreshold> find(String code);

    void save(ScheduledBillingThreshold item);

    boolean remove(String code);

    List<ScheduledBillingThreshold> list();
}
