package com.acme.finance.fpna.headcountplan.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan claims by code. */
public interface HeadcountPlanClaimStore {
    Optional<HeadcountPlanClaim> find(String code);

    void save(HeadcountPlanClaim item);

    boolean remove(String code);

    List<HeadcountPlanClaim> list();
}
