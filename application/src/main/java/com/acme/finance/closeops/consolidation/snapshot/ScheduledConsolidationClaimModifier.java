package com.acme.finance.closeops.consolidation.snapshot;

/** One step of the scheduled consolidation claim calculation. */
public interface ScheduledConsolidationClaimModifier {
    String describe();

    double adjust(ScheduledConsolidationClaim item, double value);
}
