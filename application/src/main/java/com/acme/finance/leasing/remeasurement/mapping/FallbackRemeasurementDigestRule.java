package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;

/** A rule a fallback remeasurement digest must pass. Check returns its problems, or none. */
public interface FallbackRemeasurementDigestRule {
    List<String> check(FallbackRemeasurementDigest item);
}
