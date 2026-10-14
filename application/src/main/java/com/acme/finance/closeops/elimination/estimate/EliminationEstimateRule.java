package com.acme.finance.closeops.elimination.estimate;

import java.util.List;

/** A rule a elimination estimate must pass. Check returns its problems, or none. */
public interface EliminationEstimateRule {
    List<String> check(EliminationEstimate item);
}
