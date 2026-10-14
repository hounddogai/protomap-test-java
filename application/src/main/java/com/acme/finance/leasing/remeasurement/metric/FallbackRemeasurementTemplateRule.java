package com.acme.finance.leasing.remeasurement.metric;

import java.util.List;

/** A rule a fallback remeasurement template must pass. Check returns its problems, or none. */
public interface FallbackRemeasurementTemplateRule {
    List<String> check(FallbackRemeasurementTemplate item);
}
