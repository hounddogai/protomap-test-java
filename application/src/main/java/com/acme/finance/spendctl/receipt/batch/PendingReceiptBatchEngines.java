package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingReceiptBatchEngines {
    private PendingReceiptBatchEngines() {}

    public static PendingReceiptBatchEngine defaultPendingReceiptBatchEngine(Registry flags) {
        return new PendingReceiptBatchEngine(
                new ArrayList<>(List.of(
                        new FlaggedPendingReceiptBatchAdjuster(flags, "pending-receipt-batch-fallback", -9.0),
                        new PercentPendingReceiptBatchAdjuster(5.6),
                        new RoundingPendingReceiptBatchAdjuster(0.5),
                        new TieredPendingReceiptBatchAdjuster(
                                new ArrayList<>(List.of(228.0, 1747.0, 2970.0, 9255.0)),
                                new ArrayList<>(List.of(1.09, 0.96, 1.0, 1.01))),
                        new MinimumPendingReceiptBatchAdjuster(37.9))),
                new ArrayList<>(),
                2.6,
                39359.2);
    }
}
