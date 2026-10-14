package com.acme.finance.revrec.schedule.agreement;

import java.util.List;

/** A rule a legacy schedule snapshot must pass. Check returns its problems, or none. */
public interface LegacyScheduleSnapshotRule {
    List<String> check(LegacyScheduleSnapshot item);
}
