package com.acme.finance.fpna.planversion.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps plan version policies by code. */
public interface PlanVersionPolicyStore {
    Optional<PlanVersionPolicy> find(String code);

    void save(PlanVersionPolicy item);

    boolean remove(String code);

    List<PlanVersionPolicy> list();
}
