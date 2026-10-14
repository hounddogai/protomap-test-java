package com.acme.finance.fpna.variance.variancebundle;

import java.util.List;

/** A rule a weighted variance bundle must pass. Check returns its problems, or none. */
public interface WeightedVarianceBundleRule {
    List<String> check(WeightedVarianceBundle item);
}
