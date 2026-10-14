package com.acme.finance.revrec.billing.billingsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps batched billing groups by code. */
public interface BatchedBillingGroupStore {
    Optional<BatchedBillingGroup> find(String code);

    void save(BatchedBillingGroup item);

    boolean remove(String code);

    List<BatchedBillingGroup> list();
}
