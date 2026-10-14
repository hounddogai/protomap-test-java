package com.acme.finance.spendctl.policybreach.plan;

import java.util.List;
import java.util.Optional;

/** Keeps rolling policy breach segments by code. */
public interface RollingPolicyBreachSegmentStore {
    Optional<RollingPolicyBreachSegment> find(String code);

    void save(RollingPolicyBreachSegment item);

    boolean remove(String code);

    List<RollingPolicyBreachSegment> list();
}
