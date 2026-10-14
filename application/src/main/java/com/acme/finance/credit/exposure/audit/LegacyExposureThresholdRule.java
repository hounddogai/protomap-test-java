package com.acme.finance.credit.exposure.audit;

import java.util.List;

/** A rule a legacy exposure threshold must pass. Check returns its problems, or none. */
public interface LegacyExposureThresholdRule {
    List<String> check(LegacyExposureThreshold item);
}
