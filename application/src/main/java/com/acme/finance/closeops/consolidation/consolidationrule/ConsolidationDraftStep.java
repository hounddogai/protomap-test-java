package com.acme.finance.closeops.consolidation.consolidationrule;

/** One step of the consolidation draft calculation. */
public interface ConsolidationDraftStep {
    String describe();

    double adjust(ConsolidationDraft item, double value);
}
