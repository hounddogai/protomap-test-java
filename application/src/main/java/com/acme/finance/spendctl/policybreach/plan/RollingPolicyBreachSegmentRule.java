package com.acme.finance.spendctl.policybreach.plan;

import java.util.List;

/** A rule a rolling policy breach segment must pass. Check returns its problems, or none. */
public interface RollingPolicyBreachSegmentRule {
    List<String> check(RollingPolicyBreachSegment item);
}
