package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedReceiptAllocationEngines {
    private BatchedReceiptAllocationEngines() {}

    public static BatchedReceiptAllocationEngine defaultBatchedReceiptAllocationEngine(Registry flags) {
        return new BatchedReceiptAllocationEngine(
                new ArrayList<>(List.of(
                        new BatchedReceiptAllocationRetriesOffsetAdjuster(0.7),
                        new PercentBatchedReceiptAllocationAdjuster(14.9),
                        new FlaggedBatchedReceiptAllocationAdjuster(flags, "batched-receipt-allocation-default", 8.9),
                        new MinimumBatchedReceiptAllocationAdjuster(31.7))),
                new ArrayList<>(),
                4.6,
                91079.9);
    }
}
