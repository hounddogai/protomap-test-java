package com.acme.finance.credit.creditline.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps credit line milestones by code. */
public interface CreditLineMilestoneStore {
    Optional<CreditLineMilestone> find(String code);

    void save(CreditLineMilestone item);

    boolean remove(String code);

    List<CreditLineMilestone> list();
}
