package com.acme.finance.leasing.renewal.policy;

import java.util.List;
import java.util.Optional;

/** Keeps rolling renewal milestones by code. */
public interface RollingRenewalMilestoneStore {
    Optional<RollingRenewalMilestone> find(String code);

    void save(RollingRenewalMilestone item);

    boolean remove(String code);

    List<RollingRenewalMilestone> list();
}
