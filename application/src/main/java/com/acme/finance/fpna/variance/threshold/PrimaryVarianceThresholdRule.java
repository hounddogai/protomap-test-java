package com.acme.finance.fpna.variance.threshold;

import java.util.List;

/** A rule a primary variance threshold must pass. Check returns its problems, or none. */
public interface PrimaryVarianceThresholdRule {
    List<String> check(PrimaryVarianceThreshold item);
}
