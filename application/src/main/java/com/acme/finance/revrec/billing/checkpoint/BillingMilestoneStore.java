package com.acme.finance.revrec.billing.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps billing milestones by code. */
public interface BillingMilestoneStore {
    Optional<BillingMilestone> find(String code);

    void save(BillingMilestone item);

    boolean remove(String code);

    List<BillingMilestone> list();
}
