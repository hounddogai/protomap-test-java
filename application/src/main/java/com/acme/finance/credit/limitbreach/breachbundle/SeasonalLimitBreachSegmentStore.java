package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal limit breach segments by code. */
public interface SeasonalLimitBreachSegmentStore {
    Optional<SeasonalLimitBreachSegment> find(String code);

    void save(SeasonalLimitBreachSegment item);

    boolean remove(String code);

    List<SeasonalLimitBreachSegment> list();
}
