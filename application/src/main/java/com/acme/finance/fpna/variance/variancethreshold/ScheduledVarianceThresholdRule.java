package com.acme.finance.fpna.variance.variancethreshold;

import java.util.List;

/** A rule a scheduled variance threshold must pass. Check returns its problems, or none. */
public interface ScheduledVarianceThresholdRule {
    List<String> check(ScheduledVarianceThreshold item);
}
