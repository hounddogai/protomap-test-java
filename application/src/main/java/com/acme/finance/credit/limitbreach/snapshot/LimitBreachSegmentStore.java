package com.acme.finance.credit.limitbreach.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach segments by code. */
public interface LimitBreachSegmentStore {
    Optional<LimitBreachSegment> find(String code);

    void save(LimitBreachSegment item);

    boolean remove(String code);

    List<LimitBreachSegment> list();
}
