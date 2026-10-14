package com.acme.finance.credit.creditline.checkpoint;

/** One step of the credit line allocation calculation. */
public interface CreditLineAllocationStep {
    String describe();

    double adjust(CreditLineAllocation item, double value);
}
