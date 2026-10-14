package com.acme.finance.leasing.remeasurement.rule;

import java.util.List;

/** A rule a capped remeasurement baseline must pass. Check returns its problems, or none. */
public interface CappedRemeasurementBaselineRule {
    List<String> check(CappedRemeasurementBaseline item);
}
