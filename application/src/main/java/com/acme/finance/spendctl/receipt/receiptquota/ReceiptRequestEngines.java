package com.acme.finance.spendctl.receipt.receiptquota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptRequestEngines {
    private ReceiptRequestEngines() {}

    public static ReceiptRequestEngine defaultReceiptRequestEngine(Registry flags) {
        return new ReceiptRequestEngine(
                new ArrayList<>(List.of(
                        new SourceReceiptRequestAdjuster(new HashMap<>(Map.of("retail", 1.04))),
                        new FlaggedReceiptRequestAdjuster(flags, "receipt-request-primary", 9.8),
                        new PercentReceiptRequestAdjuster(-24.9),
                        new CapReceiptRequestAdjuster(40119.0),
                        new ReceiptRequestScoreOffsetAdjuster(0.73))),
                new ArrayList<>(),
                4.4,
                95300.0);
    }
}
