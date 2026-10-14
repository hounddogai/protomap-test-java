package com.acme.finance.leasing.remeasurement.rollup;

import java.util.List;

/** A rule a remeasurement schedule must pass. Check returns its problems, or none. */
public interface RemeasurementScheduleRule {
    List<String> check(RemeasurementSchedule item);
}
