package com.acme.finance.credit.limitbreach.snapshot;

import java.util.List;

/** A rule a limit breach segment must pass. Check returns its problems, or none. */
public interface LimitBreachSegmentRule {
    List<String> check(LimitBreachSegment item);
}
