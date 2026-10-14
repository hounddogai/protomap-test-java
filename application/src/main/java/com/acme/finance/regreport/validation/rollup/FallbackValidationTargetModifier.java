package com.acme.finance.regreport.validation.rollup;

/** One step of the fallback validation target calculation. */
public interface FallbackValidationTargetModifier {
    String describe();

    double adjust(FallbackValidationTarget item, double value);
}
