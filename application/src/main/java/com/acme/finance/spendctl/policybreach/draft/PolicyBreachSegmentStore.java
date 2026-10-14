package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach segments by code. */
public interface PolicyBreachSegmentStore {
    Optional<PolicyBreachSegment> find(String code);

    void save(PolicyBreachSegment item);

    boolean remove(String code);

    List<PolicyBreachSegment> list();
}
