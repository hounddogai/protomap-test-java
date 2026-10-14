package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;

/** A rule a remeasurement claim must pass. Check returns its problems, or none. */
public interface RemeasurementClaimRule {
    List<String> check(RemeasurementClaim item);
}
