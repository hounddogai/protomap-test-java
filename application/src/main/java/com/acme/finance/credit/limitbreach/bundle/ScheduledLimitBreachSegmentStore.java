package com.acme.finance.credit.limitbreach.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled limit breach segments by code. */
public interface ScheduledLimitBreachSegmentStore {
    Optional<ScheduledLimitBreachSegment> find(String code);

    void save(ScheduledLimitBreachSegment item);

    boolean remove(String code);

    List<ScheduledLimitBreachSegment> list();
}
