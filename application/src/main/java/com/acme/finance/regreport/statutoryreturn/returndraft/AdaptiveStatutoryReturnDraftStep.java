package com.acme.finance.regreport.statutoryreturn.returndraft;

/** One step of the adaptive statutory return draft calculation. */
public interface AdaptiveStatutoryReturnDraftStep {
    String describe();

    double adjust(AdaptiveStatutoryReturnDraft item, double value);
}
