package com.acme.finance.leasing.renewal.claim;

import java.util.List;
import java.util.Optional;

/** Keeps renewal milestones by code. */
public interface RenewalMilestoneStore {
    Optional<RenewalMilestone> find(String code);

    void save(RenewalMilestone item);

    boolean remove(String code);

    List<RenewalMilestone> list();
}
