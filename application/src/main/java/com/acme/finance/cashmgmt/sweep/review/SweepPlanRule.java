package com.acme.finance.cashmgmt.sweep.review;

import java.util.List;

/** A rule a sweep plan must pass. Check returns its problems, or none. */
public interface SweepPlanRule {
    List<String> check(SweepPlan item);
}
