package com.acme.finance.leasing.remeasurement.policy;

import java.util.List;

/** A rule a remeasurement policy must pass. Check returns its problems, or none. */
public interface RemeasurementPolicyRule {
    List<String> check(RemeasurementPolicy item);
}
