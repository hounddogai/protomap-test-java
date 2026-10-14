package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.List;

/** A rule a rolling statutory return estimate must pass. Check returns its problems, or none. */
public interface RollingStatutoryReturnEstimateRule {
    List<String> check(RollingStatutoryReturnEstimate item);
}
