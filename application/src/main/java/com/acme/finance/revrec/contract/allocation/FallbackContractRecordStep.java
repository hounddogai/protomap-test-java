package com.acme.finance.revrec.contract.allocation;

/** One step of the fallback contract record calculation. */
public interface FallbackContractRecordStep {
    String describe();

    double adjust(FallbackContractRecord item, double value);
}
