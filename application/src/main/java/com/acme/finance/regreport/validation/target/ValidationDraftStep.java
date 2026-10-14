package com.acme.finance.regreport.validation.target;

/** One step of the validation draft calculation. */
public interface ValidationDraftStep {
    String describe();

    double adjust(ValidationDraft item, double value);
}
