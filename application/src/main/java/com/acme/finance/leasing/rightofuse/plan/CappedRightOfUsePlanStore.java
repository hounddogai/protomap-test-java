package com.acme.finance.leasing.rightofuse.plan;

import java.util.List;
import java.util.Optional;

/** Keeps capped right of use plans by code. */
public interface CappedRightOfUsePlanStore {
    Optional<CappedRightOfUsePlan> find(String code);

    void save(CappedRightOfUsePlan item);

    boolean remove(String code);

    List<CappedRightOfUsePlan> list();
}
