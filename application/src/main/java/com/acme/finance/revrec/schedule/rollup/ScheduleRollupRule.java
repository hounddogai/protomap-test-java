package com.acme.finance.revrec.schedule.rollup;

import java.util.List;

/** A rule a schedule rollup must pass. Check returns its problems, or none. */
public interface ScheduleRollupRule {
    List<String> check(ScheduleRollup item);
}
