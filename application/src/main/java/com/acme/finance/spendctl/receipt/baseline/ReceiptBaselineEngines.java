package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptBaselineEngines {
    private ReceiptBaselineEngines() {}

    public static ReceiptBaselineEngine defaultReceiptBaselineEngine(Registry flags) {
        return new ReceiptBaselineEngine(
                new ArrayList<>(List.of(
                        new RoundingReceiptBaselineAdjuster(1.0),
                        new FlaggedReceiptBaselineAdjuster(flags, "receipt-baseline-lenient", -5.4),
                        new MinimumReceiptBaselineAdjuster(32.4),
                        new ReceiptBaselineBookingDateOffsetAdjuster(0.9),
                        new CapReceiptBaselineAdjuster(41303.0),
                        new LabelReceiptBaselineAdjuster(new HashMap<>(Map.of("online", 1.35, "west", 0.97, "south", 1.38))))),
                new ArrayList<>(),
                1.8,
                45605.8);
    }
}
