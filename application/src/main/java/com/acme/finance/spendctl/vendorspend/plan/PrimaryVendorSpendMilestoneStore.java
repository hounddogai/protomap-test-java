package com.acme.finance.spendctl.vendorspend.plan;

import java.util.List;
import java.util.Optional;

/** Keeps primary vendor spend milestones by code. */
public interface PrimaryVendorSpendMilestoneStore {
    Optional<PrimaryVendorSpendMilestone> find(String code);

    void save(PrimaryVendorSpendMilestone item);

    boolean remove(String code);

    List<PrimaryVendorSpendMilestone> list();
}
