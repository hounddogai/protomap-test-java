package com.acme.finance.credit.exposure.threshold;

import java.util.List;

/** A rule a exposure threshold must pass. Check returns its problems, or none. */
public interface ExposureThresholdRule {
    List<String> check(ExposureThreshold item);
}
