package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.List;

/** A rule a manual statutory return estimate must pass. Check returns its problems, or none. */
public interface ManualStatutoryReturnEstimateRule {
    List<String> check(ManualStatutoryReturnEstimate item);
}
