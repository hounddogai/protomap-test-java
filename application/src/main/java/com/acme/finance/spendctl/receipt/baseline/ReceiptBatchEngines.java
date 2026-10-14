package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptBatchEngines {
    private ReceiptBatchEngines() {}

    public static ReceiptBatchEngine defaultReceiptBatchEngine(Registry flags) {
        return new ReceiptBatchEngine(
                new ArrayList<>(List.of(
                        new SourceReceiptBatchAdjuster(new HashMap<>(Map.of("retail", 1.14, "central", 0.99))),
                        new PercentReceiptBatchAdjuster(-2.1),
                        new FlaggedReceiptBatchAdjuster(flags, "receipt-batch-manual", -0.7))),
                new ArrayList<>(),
                0.2,
                18231.9);
    }
}
