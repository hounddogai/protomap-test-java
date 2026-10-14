package com.acme.finance.revrec.contract.baseline;

/** One step of the fallback contract exception calculation. */
public interface FallbackContractExceptionModifier {
    String describe();

    double adjust(FallbackContractException item, double value);
}
