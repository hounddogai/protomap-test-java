package com.acme.finance.credit.rating.cycle;

import java.util.List;

/** A rule a adaptive rating cycle must pass. Check returns its problems, or none. */
public interface AdaptiveRatingCycleRule {
    List<String> check(AdaptiveRatingCycle item);
}
