package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.List;

/** A rule a scheduled statutory return estimate must pass. Check returns its problems, or none. */
public interface ScheduledStatutoryReturnEstimateRule {
    List<String> check(ScheduledStatutoryReturnEstimate item);
}
