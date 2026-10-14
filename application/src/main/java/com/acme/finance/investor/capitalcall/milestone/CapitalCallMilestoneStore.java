package com.acme.finance.investor.capitalcall.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps capital call milestones by code. */
public interface CapitalCallMilestoneStore {
    Optional<CapitalCallMilestone> find(String code);

    void save(CapitalCallMilestone item);

    boolean remove(String code);

    List<CapitalCallMilestone> list();
}
