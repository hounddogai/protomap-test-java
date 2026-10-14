package com.acme.finance.investor.allocation.allocationwindow;

/** One step of the batched allocation agreement calculation. */
public interface BatchedAllocationAgreementModifier {
    String describe();

    double adjust(BatchedAllocationAgreement item, double value);
}
