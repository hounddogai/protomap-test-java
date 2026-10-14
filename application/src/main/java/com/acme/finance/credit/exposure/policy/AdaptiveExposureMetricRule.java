package com.acme.finance.credit.exposure.policy;

import java.util.List;

/** A rule a adaptive exposure metric must pass. Check returns its problems, or none. */
public interface AdaptiveExposureMetricRule {
    List<String> check(AdaptiveExposureMetric item);
}
