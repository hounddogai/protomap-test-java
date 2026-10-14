package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.List;

/** A rule a weighted statutory return cycle must pass. Check returns its problems, or none. */
public interface WeightedStatutoryReturnCycleRule {
    List<String> check(WeightedStatutoryReturnCycle item);
}
