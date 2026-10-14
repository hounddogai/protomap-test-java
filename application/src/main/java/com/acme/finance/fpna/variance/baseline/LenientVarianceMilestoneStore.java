package com.acme.finance.fpna.variance.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps lenient variance milestones by code. */
public interface LenientVarianceMilestoneStore {
    Optional<LenientVarianceMilestone> find(String code);

    void save(LenientVarianceMilestone item);

    boolean remove(String code);

    List<LenientVarianceMilestone> list();
}
