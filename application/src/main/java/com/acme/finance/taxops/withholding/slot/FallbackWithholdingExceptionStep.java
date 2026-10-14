package com.acme.finance.taxops.withholding.slot;

/** One step of the fallback withholding exception calculation. */
public interface FallbackWithholdingExceptionStep {
    String describe();

    double adjust(FallbackWithholdingException item, double value);
}
