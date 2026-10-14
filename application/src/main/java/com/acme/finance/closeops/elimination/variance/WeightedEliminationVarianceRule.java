package com.acme.finance.closeops.elimination.variance;

import java.util.List;

/** A rule a weighted elimination variance must pass. Check returns its problems, or none. */
public interface WeightedEliminationVarianceRule {
    List<String> check(WeightedEliminationVariance item);
}
