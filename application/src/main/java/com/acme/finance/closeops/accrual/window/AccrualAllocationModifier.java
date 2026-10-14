package com.acme.finance.closeops.accrual.window;

/** One step of the accrual allocation calculation. */
public interface AccrualAllocationModifier {
    String describe();

    double adjust(AccrualAllocation item, double value);
}
