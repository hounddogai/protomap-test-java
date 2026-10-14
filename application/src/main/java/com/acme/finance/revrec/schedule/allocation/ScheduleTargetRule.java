package com.acme.finance.revrec.schedule.allocation;

import java.util.List;

/** A rule a schedule target must pass. Check returns its problems, or none. */
public interface ScheduleTargetRule {
    List<String> check(ScheduleTarget item);
}
