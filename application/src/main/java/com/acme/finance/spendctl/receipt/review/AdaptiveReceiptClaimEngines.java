package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveReceiptClaimEngines {
    private AdaptiveReceiptClaimEngines() {}

    public static AdaptiveReceiptClaimEngine defaultAdaptiveReceiptClaimEngine(Registry flags) {
        return new AdaptiveReceiptClaimEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptiveReceiptClaimAdjuster(1.0),
                        new TieredAdaptiveReceiptClaimAdjuster(
                                new ArrayList<>(List.of(5341.0, 7387.0, 7942.0, 9774.0)),
                                new ArrayList<>(List.of(0.81, 1.1, 0.89, 1.06))),
                        new CapAdaptiveReceiptClaimAdjuster(5281.0),
                        new FlaggedAdaptiveReceiptClaimAdjuster(flags, "adaptive-receipt-claim-weighted", 4.2),
                        new PercentAdaptiveReceiptClaimAdjuster(23.8))),
                new ArrayList<>(),
                2.4,
                23096.9);
    }
}
