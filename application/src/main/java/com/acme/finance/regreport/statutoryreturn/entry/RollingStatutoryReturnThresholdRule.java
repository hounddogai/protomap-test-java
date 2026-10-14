package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.List;

/** A rule a rolling statutory return threshold must pass. Check returns its problems, or none. */
public interface RollingStatutoryReturnThresholdRule {
    List<String> check(RollingStatutoryReturnThreshold item);
}
