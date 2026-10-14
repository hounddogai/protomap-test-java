package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveReceiptRequestEngines {
    private AdaptiveReceiptRequestEngines() {}

    public static AdaptiveReceiptRequestEngine defaultAdaptiveReceiptRequestEngine(Registry flags) {
        return new AdaptiveReceiptRequestEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveReceiptRequestAdjuster(5.9),
                        new CapAdaptiveReceiptRequestAdjuster(27664.0),
                        new FlaggedAdaptiveReceiptRequestAdjuster(flags, "adaptive-receipt-request-fallback", 1.7),
                        new MinimumAdaptiveReceiptRequestAdjuster(44.9),
                        new TieredAdaptiveReceiptRequestAdjuster(
                                new ArrayList<>(List.of(1365.0, 5702.0, 8564.0)),
                                new ArrayList<>(List.of(1.06, 1.18, 0.89))),
                        new RoundingAdaptiveReceiptRequestAdjuster(5.0))),
                new ArrayList<>(),
                4.3,
                77757.6);
    }
}
