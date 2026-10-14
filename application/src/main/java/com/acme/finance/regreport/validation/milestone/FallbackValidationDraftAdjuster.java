package com.acme.finance.regreport.validation.milestone;

/** One step of the fallback validation draft calculation. */
public interface FallbackValidationDraftAdjuster {
    String describe();

    double adjust(FallbackValidationDraft item, double value);
}
