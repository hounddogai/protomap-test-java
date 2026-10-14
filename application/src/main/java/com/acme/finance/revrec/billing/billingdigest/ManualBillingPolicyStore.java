package com.acme.finance.revrec.billing.billingdigest;

import java.util.List;
import java.util.Optional;

/** Keeps manual billing policies by code. */
public interface ManualBillingPolicyStore {
    Optional<ManualBillingPolicy> find(String code);

    void save(ManualBillingPolicy item);

    boolean remove(String code);

    List<ManualBillingPolicy> list();
}
