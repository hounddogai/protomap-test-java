package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;

/** A rule a policy breach segment must pass. Check returns its problems, or none. */
public interface PolicyBreachSegmentRule {
    List<String> check(PolicyBreachSegment item);
}
