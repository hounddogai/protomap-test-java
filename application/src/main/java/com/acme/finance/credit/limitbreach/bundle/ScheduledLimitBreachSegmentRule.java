package com.acme.finance.credit.limitbreach.bundle;

import java.util.List;

/** A rule a scheduled limit breach segment must pass. Check returns its problems, or none. */
public interface ScheduledLimitBreachSegmentRule {
    List<String> check(ScheduledLimitBreachSegment item);
}
