package com.acme.finance.leasing.remeasurement.window;

import java.util.List;

/** A rule a capped remeasurement schedule must pass. Check returns its problems, or none. */
public interface CappedRemeasurementScheduleRule {
    List<String> check(CappedRemeasurementSchedule item);
}
