package com.acme.finance.leasing.remeasurement.claim;

import java.util.List;

/** A rule a fallback remeasurement rollup must pass. Check returns its problems, or none. */
public interface FallbackRemeasurementRollupRule {
    List<String> check(FallbackRemeasurementRollup item);
}
