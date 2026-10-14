package com.acme.finance.revrec.schedule.allocation;

import java.util.List;

/** A rule a schedule plan must pass. Check returns its problems, or none. */
public interface SchedulePlanRule {
    List<String> check(SchedulePlan item);
}
