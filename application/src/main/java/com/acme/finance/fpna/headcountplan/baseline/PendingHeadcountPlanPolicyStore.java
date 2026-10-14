package com.acme.finance.fpna.headcountplan.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps pending headcount plan policies by code. */
public interface PendingHeadcountPlanPolicyStore {
    Optional<PendingHeadcountPlanPolicy> find(String code);

    void save(PendingHeadcountPlanPolicy item);

    boolean remove(String code);

    List<PendingHeadcountPlanPolicy> list();
}
