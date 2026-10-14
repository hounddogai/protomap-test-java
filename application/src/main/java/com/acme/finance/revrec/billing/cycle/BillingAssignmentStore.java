package com.acme.finance.revrec.billing.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps billing assignments by code. */
public interface BillingAssignmentStore {
    Optional<BillingAssignment> find(String code);

    void save(BillingAssignment item);

    boolean remove(String code);

    List<BillingAssignment> list();
}
