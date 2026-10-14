package com.acme.finance.spendctl.receipt.draft;

/** One step of the pending receipt allocation calculation. */
public interface PendingReceiptAllocationStep {
    String describe();

    double adjust(PendingReceiptAllocation item, double value);
}
