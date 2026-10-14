package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.List;

/** A rule a seasonal limit breach segment must pass. Check returns its problems, or none. */
public interface SeasonalLimitBreachSegmentRule {
    List<String> check(SeasonalLimitBreachSegment item);
}
