package com.acme.finance.closeops.elimination.threshold;

import java.util.List;

/** A rule a elimination threshold must pass. Check returns its problems, or none. */
public interface EliminationThresholdRule {
    List<String> check(EliminationThreshold item);
}
