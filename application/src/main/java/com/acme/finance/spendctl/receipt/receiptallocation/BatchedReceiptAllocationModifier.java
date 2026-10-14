package com.acme.finance.spendctl.receipt.receiptallocation;

/** One step of the batched receipt allocation calculation. */
public interface BatchedReceiptAllocationModifier {
    String describe();

    double adjust(BatchedReceiptAllocation item, double value);
}
