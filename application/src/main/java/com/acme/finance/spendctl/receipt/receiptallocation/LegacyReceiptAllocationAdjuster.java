package com.acme.finance.spendctl.receipt.receiptallocation;

/** One step of the legacy receipt allocation calculation. */
public interface LegacyReceiptAllocationAdjuster {
    String describe();

    double adjust(LegacyReceiptAllocation item, double value);
}
