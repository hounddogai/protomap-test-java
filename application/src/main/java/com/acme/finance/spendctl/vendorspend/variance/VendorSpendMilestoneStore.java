package com.acme.finance.spendctl.vendorspend.variance;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend milestones by code. */
public interface VendorSpendMilestoneStore {
    Optional<VendorSpendMilestone> find(String code);

    void save(VendorSpendMilestone item);

    boolean remove(String code);

    List<VendorSpendMilestone> list();
}
