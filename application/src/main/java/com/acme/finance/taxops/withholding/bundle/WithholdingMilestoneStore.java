package com.acme.finance.taxops.withholding.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps withholding milestones by code. */
public interface WithholdingMilestoneStore {
    Optional<WithholdingMilestone> find(String code);

    void save(WithholdingMilestone item);

    boolean remove(String code);

    List<WithholdingMilestone> list();
}
