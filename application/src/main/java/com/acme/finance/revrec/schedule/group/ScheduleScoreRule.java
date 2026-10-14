package com.acme.finance.revrec.schedule.group;

import java.util.List;

/** A rule a schedule score must pass. Check returns its problems, or none. */
public interface ScheduleScoreRule {
    List<String> check(ScheduleScore item);
}
