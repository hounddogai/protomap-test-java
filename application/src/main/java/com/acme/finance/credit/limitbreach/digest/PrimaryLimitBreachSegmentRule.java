package com.acme.finance.credit.limitbreach.digest;

import java.util.List;

/** A rule a primary limit breach segment must pass. Check returns its problems, or none. */
public interface PrimaryLimitBreachSegmentRule {
    List<String> check(PrimaryLimitBreachSegment item);
}
