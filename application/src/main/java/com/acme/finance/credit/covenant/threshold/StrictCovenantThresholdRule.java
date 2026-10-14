package com.acme.finance.credit.covenant.threshold;

import java.util.List;

/** A rule a strict covenant threshold must pass. Check returns its problems, or none. */
public interface StrictCovenantThresholdRule {
    List<String> check(StrictCovenantThreshold item);
}
