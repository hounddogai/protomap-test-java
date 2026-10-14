package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;

/** A rule a remeasurement assignment must pass. Check returns its problems, or none. */
public interface RemeasurementAssignmentRule {
    List<String> check(RemeasurementAssignment item);
}
