package com.acme.finance.closeops.consolidation.reservation;

import java.util.List;

/** A rule a weighted consolidation estimate must pass. Check returns its problems, or none. */
public interface WeightedConsolidationEstimateRule {
    List<String> check(WeightedConsolidationEstimate item);
}
