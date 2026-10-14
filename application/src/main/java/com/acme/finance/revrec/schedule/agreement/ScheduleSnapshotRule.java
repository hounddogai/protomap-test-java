package com.acme.finance.revrec.schedule.agreement;

import java.util.List;

/** A rule a schedule snapshot must pass. Check returns its problems, or none. */
public interface ScheduleSnapshotRule {
    List<String> check(ScheduleSnapshot item);
}
