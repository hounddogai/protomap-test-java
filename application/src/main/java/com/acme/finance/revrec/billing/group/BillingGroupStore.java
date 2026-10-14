package com.acme.finance.revrec.billing.group;

import java.util.List;
import java.util.Optional;

/** Keeps billing groups by code. */
public interface BillingGroupStore {
    Optional<BillingGroup> find(String code);

    void save(BillingGroup item);

    boolean remove(String code);

    List<BillingGroup> list();
}
