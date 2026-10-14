package com.acme.finance.fpna.headcountplan.planledger;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan policies by code. */
public interface HeadcountPlanPolicyStore {
    Optional<HeadcountPlanPolicy> find(String code);

    void save(HeadcountPlanPolicy item);

    boolean remove(String code);

    List<HeadcountPlanPolicy> list();
}
