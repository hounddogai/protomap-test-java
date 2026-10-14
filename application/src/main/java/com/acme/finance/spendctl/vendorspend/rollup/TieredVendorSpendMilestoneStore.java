package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps tiered vendor spend milestones by code. */
public interface TieredVendorSpendMilestoneStore {
    Optional<TieredVendorSpendMilestone> find(String code);

    void save(TieredVendorSpendMilestone item);

    boolean remove(String code);

    List<TieredVendorSpendMilestone> list();
}
