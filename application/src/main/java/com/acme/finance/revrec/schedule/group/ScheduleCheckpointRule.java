package com.acme.finance.revrec.schedule.group;

import java.util.List;

/** A rule a schedule checkpoint must pass. Check returns its problems, or none. */
public interface ScheduleCheckpointRule {
    List<String> check(ScheduleCheckpoint item);
}
