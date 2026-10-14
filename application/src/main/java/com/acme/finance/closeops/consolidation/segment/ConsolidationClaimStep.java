package com.acme.finance.closeops.consolidation.segment;

/** One step of the consolidation claim calculation. */
public interface ConsolidationClaimStep {
    String describe();

    double adjust(ConsolidationClaim item, double value);
}
