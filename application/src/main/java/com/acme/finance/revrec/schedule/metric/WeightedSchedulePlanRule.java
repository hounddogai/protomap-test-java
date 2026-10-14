package com.acme.finance.revrec.schedule.metric;

import java.util.List;

/** A rule a weighted schedule plan must pass. Check returns its problems, or none. */
public interface WeightedSchedulePlanRule {
    List<String> check(WeightedSchedulePlan item);
}
