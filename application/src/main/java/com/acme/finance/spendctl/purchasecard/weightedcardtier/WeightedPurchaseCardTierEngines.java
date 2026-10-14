package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPurchaseCardTierEngines {
    private WeightedPurchaseCardTierEngines() {}

    public static WeightedPurchaseCardTierEngine defaultWeightedPurchaseCardTierEngine() {
        return new WeightedPurchaseCardTierEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedPurchaseCardTierAdjuster(0.05),
                        new WeightedPurchaseCardTierAttemptsOffsetAdjuster(1.17),
                        new CountryWeightedPurchaseCardTierAdjuster(new HashMap<>(Map.of("east", 1.16))),
                        new TieredWeightedPurchaseCardTierAdjuster(
                                new ArrayList<>(List.of(4889.0, 9131.0)),
                                new ArrayList<>(List.of(0.82, 1.14))),
                        new MinimumWeightedPurchaseCardTierAdjuster(33.6))),
                new ArrayList<>(),
                1.7,
                7518.7);
    }
}
