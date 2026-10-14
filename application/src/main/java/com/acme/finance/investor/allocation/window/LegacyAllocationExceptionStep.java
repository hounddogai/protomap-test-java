package com.acme.finance.investor.allocation.window;

/** One step of the legacy allocation exception calculation. */
public interface LegacyAllocationExceptionStep {
    String describe();

    double adjust(LegacyAllocationException item, double value);
}
