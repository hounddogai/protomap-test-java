package com.acme.finance.revrec.billing.budget;

import java.util.List;
import java.util.Optional;

/** Keeps regional billing estimates by code. */
public interface RegionalBillingEstimateStore {
    Optional<RegionalBillingEstimate> find(String code);

    void save(RegionalBillingEstimate item);

    boolean remove(String code);

    List<RegionalBillingEstimate> list();
}
