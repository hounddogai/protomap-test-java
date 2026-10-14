package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.List;

/** A rule a manual remeasurement policy must pass. Check returns its problems, or none. */
public interface ManualRemeasurementPolicyRule {
    List<String> check(ManualRemeasurementPolicy item);
}
