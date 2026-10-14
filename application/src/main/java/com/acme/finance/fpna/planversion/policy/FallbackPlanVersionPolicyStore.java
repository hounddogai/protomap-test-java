package com.acme.finance.fpna.planversion.policy;

import java.util.List;
import java.util.Optional;

/** Keeps fallback plan version policies by code. */
public interface FallbackPlanVersionPolicyStore {
    Optional<FallbackPlanVersionPolicy> find(String code);

    void save(FallbackPlanVersionPolicy item);

    boolean remove(String code);

    List<FallbackPlanVersionPolicy> list();
}
