package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;

/** A rule a remeasurement allocation must pass. Check returns its problems, or none. */
public interface RemeasurementAllocationRule {
    List<String> check(RemeasurementAllocation item);
}
