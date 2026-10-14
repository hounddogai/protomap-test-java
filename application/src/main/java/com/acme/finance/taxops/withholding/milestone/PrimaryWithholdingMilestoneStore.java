package com.acme.finance.taxops.withholding.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps primary withholding milestones by code. */
public interface PrimaryWithholdingMilestoneStore {
    Optional<PrimaryWithholdingMilestone> find(String code);

    void save(PrimaryWithholdingMilestone item);

    boolean remove(String code);

    List<PrimaryWithholdingMilestone> list();
}
