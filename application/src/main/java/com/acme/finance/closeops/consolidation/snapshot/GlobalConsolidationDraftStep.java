package com.acme.finance.closeops.consolidation.snapshot;

/** One step of the global consolidation draft calculation. */
public interface GlobalConsolidationDraftStep {
    String describe();

    double adjust(GlobalConsolidationDraft item, double value);
}
