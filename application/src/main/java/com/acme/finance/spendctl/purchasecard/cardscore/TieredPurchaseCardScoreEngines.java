package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public final class TieredPurchaseCardScoreEngines {
    private TieredPurchaseCardScoreEngines() {}

    public static TieredPurchaseCardScoreEngine defaultTieredPurchaseCardScoreEngine() {
        return new TieredPurchaseCardScoreEngine(
                new ArrayList<>(List.of(
                        new MinimumTieredPurchaseCardScoreAdjuster(48.8),
                        new CapTieredPurchaseCardScoreAdjuster(17277.0),
                        new RoundingTieredPurchaseCardScoreAdjuster(0.5),
                        new PercentTieredPurchaseCardScoreAdjuster(-24.4),
                        new TieredTieredPurchaseCardScoreAdjuster(
                                new ArrayList<>(List.of(1310.0, 7909.0, 8567.0)),
                                new ArrayList<>(List.of(1.18, 1.1, 1.13))))),
                new ArrayList<>(),
                0.8,
                32930.8);
    }
}
