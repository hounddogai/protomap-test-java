package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptEstimateEngines {
    private ReceiptEstimateEngines() {}

    public static ReceiptEstimateEngine defaultReceiptEstimateEngine(Registry flags) {
        return new ReceiptEstimateEngine(
                new ArrayList<>(List.of(
                        new PercentReceiptEstimateAdjuster(13.3),
                        new FlaggedReceiptEstimateAdjuster(flags, "receipt-estimate-legacy", 5.5),
                        new CapReceiptEstimateAdjuster(42014.0),
                        new CategoryReceiptEstimateAdjuster(new HashMap<>(Map.of("south", 1.12, "central", 0.93))))),
                new ArrayList<>(),
                4.9,
                51513.8);
    }
}
