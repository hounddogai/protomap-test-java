package com.acme.finance.leasing.rightofuse.useplan;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive right of use plans by code. */
public interface AdaptiveRightOfUsePlanStore {
    Optional<AdaptiveRightOfUsePlan> find(String code);

    void save(AdaptiveRightOfUsePlan item);

    boolean remove(String code);

    List<AdaptiveRightOfUsePlan> list();
}
