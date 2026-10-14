package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public final class LegacyReceiptAllocationEngines {
    private LegacyReceiptAllocationEngines() {}

    public static LegacyReceiptAllocationEngine defaultLegacyReceiptAllocationEngine() {
        return new LegacyReceiptAllocationEngine(
                new ArrayList<>(List.of(
                        new PercentLegacyReceiptAllocationAdjuster(-3.1),
                        new LegacyReceiptAllocationAmountOffsetAdjuster(1.91),
                        new RoundingLegacyReceiptAllocationAdjuster(5.0))),
                new ArrayList<>(),
                2.1,
                95783.8);
    }
}
