package com.acme.finance.closeops.consolidation.plan;

/** One step of the pending consolidation claim calculation. */
public interface PendingConsolidationClaimFactor {
    String describe();

    double adjust(PendingConsolidationClaim item, double value);
}
