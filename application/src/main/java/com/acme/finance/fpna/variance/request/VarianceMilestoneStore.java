package com.acme.finance.fpna.variance.request;

import java.util.List;
import java.util.Optional;

/** Keeps variance milestones by code. */
public interface VarianceMilestoneStore {
    Optional<VarianceMilestone> find(String code);

    void save(VarianceMilestone item);

    boolean remove(String code);

    List<VarianceMilestone> list();
}
