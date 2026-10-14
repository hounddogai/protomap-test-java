package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.List;

/** A rule a statutory return threshold must pass. Check returns its problems, or none. */
public interface StatutoryReturnThresholdRule {
    List<String> check(StatutoryReturnThreshold item);
}
