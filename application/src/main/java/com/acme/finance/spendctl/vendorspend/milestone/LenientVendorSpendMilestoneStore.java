package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps lenient vendor spend milestones by code. */
public interface LenientVendorSpendMilestoneStore {
    Optional<LenientVendorSpendMilestone> find(String code);

    void save(LenientVendorSpendMilestone item);

    boolean remove(String code);

    List<LenientVendorSpendMilestone> list();
}
