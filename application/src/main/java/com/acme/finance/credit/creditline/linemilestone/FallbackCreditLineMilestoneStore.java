package com.acme.finance.credit.creditline.linemilestone;

import java.util.List;
import java.util.Optional;

/** Keeps fallback credit line milestones by code. */
public interface FallbackCreditLineMilestoneStore {
    Optional<FallbackCreditLineMilestone> find(String code);

    void save(FallbackCreditLineMilestone item);

    boolean remove(String code);

    List<FallbackCreditLineMilestone> list();
}
