package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.List;

/** A rule a remeasurement segment must pass. Check returns its problems, or none. */
public interface RemeasurementSegmentRule {
    List<String> check(RemeasurementSegment item);
}
