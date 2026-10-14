package com.acme.finance.leasing.remeasurement.template;

import java.util.List;

/** A rule a lenient remeasurement window must pass. Check returns its problems, or none. */
public interface LenientRemeasurementWindowRule {
    List<String> check(LenientRemeasurementWindow item);
}
