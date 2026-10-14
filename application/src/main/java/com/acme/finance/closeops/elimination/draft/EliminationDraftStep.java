package com.acme.finance.closeops.elimination.draft;

/** One step of the elimination draft calculation. */
public interface EliminationDraftStep {
    String describe();

    double adjust(EliminationDraft item, double value);
}
