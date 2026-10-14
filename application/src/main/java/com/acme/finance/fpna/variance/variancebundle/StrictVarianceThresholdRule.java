package com.acme.finance.fpna.variance.variancebundle;

import java.util.List;

/** A rule a strict variance threshold must pass. Check returns its problems, or none. */
public interface StrictVarianceThresholdRule {
    List<String> check(StrictVarianceThreshold item);
}
