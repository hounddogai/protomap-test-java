package com.acme.finance.cashmgmt.sweep.score;

import java.util.List;

/** A rule a weighted sweep variance must pass. Check returns its problems, or none. */
public interface WeightedSweepVarianceRule {
    List<String> check(WeightedSweepVariance item);
}
