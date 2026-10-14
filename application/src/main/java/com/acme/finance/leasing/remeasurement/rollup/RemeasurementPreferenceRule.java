package com.acme.finance.leasing.remeasurement.rollup;

import java.util.List;

/** A rule a remeasurement preference must pass. Check returns its problems, or none. */
public interface RemeasurementPreferenceRule {
    List<String> check(RemeasurementPreference item);
}
