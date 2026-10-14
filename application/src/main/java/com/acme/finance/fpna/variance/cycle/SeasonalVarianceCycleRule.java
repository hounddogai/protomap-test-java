package com.acme.finance.fpna.variance.cycle;

import java.util.List;

/** A rule a seasonal variance cycle must pass. Check returns its problems, or none. */
public interface SeasonalVarianceCycleRule {
    List<String> check(SeasonalVarianceCycle item);
}
