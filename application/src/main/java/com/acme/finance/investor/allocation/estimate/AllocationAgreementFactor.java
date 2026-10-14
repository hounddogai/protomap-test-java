package com.acme.finance.investor.allocation.estimate;

/** One step of the allocation agreement calculation. */
public interface AllocationAgreementFactor {
    String describe();

    double adjust(AllocationAgreement item, double value);
}
