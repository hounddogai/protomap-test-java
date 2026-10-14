package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public final class PendingReceiptAllocationEngines {
    private PendingReceiptAllocationEngines() {}

    public static PendingReceiptAllocationEngine defaultPendingReceiptAllocationEngine() {
        return new PendingReceiptAllocationEngine(
                new ArrayList<>(List.of(
                        new PercentPendingReceiptAllocationAdjuster(16.5),
                        new RoundingPendingReceiptAllocationAdjuster(0.1),
                        new CapPendingReceiptAllocationAdjuster(23372.0),
                        new PendingReceiptAllocationGraceDaysOffsetAdjuster(0.46),
                        new TieredPendingReceiptAllocationAdjuster(
                                new ArrayList<>(List.of(5739.0, 8250.0)),
                                new ArrayList<>(List.of(0.93, 1.01))))),
                new ArrayList<>(),
                2.1,
                21439.6);
    }
}
