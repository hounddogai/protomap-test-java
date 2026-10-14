package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;

/** A rule a lenient remeasurement rollup must pass. Check returns its problems, or none. */
public interface LenientRemeasurementRollupRule {
    List<String> check(LenientRemeasurementRollup item);
}
