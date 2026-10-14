package com.acme.finance.revrec.schedule.segment;

import java.util.List;

/** A rule a legacy schedule target must pass. Check returns its problems, or none. */
public interface LegacyScheduleTargetRule {
    List<String> check(LegacyScheduleTarget item);
}
