package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ReceiptCheckpointEngines {
    private ReceiptCheckpointEngines() {}

    public static ReceiptCheckpointEngine defaultReceiptCheckpointEngine(Registry flags) {
        return new ReceiptCheckpointEngine(
                new ArrayList<>(List.of(
                        new PercentReceiptCheckpointAdjuster(-24.2),
                        new FlaggedReceiptCheckpointAdjuster(flags, "receipt-checkpoint-weighted", -0.2),
                        new RoundingReceiptCheckpointAdjuster(0.05),
                        new ReceiptCheckpointRateOffsetAdjuster(1.28),
                        new TieredReceiptCheckpointAdjuster(
                                new ArrayList<>(List.of(1556.0, 3181.0, 7146.0, 9006.0)),
                                new ArrayList<>(List.of(1.01, 0.97, 1.15, 0.81))))),
                new ArrayList<>(),
                4.7,
                60481.3);
    }
}
