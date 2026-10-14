package com.acme.finance.revrec.billing.allocation;

/** One step of the billing allocation calculation. */
public interface BillingAllocationStep {
    String describe();

    double adjust(BillingAllocation item, double value);
}
