package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.List;

/** A rule a strict statutory return threshold must pass. Check returns its problems, or none. */
public interface StrictStatutoryReturnThresholdRule {
    List<String> check(StrictStatutoryReturnThreshold item);
}
