package com.acme.finance.leasing.amortization.variance;

/** One step of the amortization allocation calculation. */
public interface AmortizationAllocationStep {
    String describe();

    double adjust(AmortizationAllocation item, double value);
}
