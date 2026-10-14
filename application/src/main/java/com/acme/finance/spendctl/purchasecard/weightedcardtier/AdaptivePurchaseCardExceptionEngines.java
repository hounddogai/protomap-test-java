package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptivePurchaseCardExceptionEngines {
    private AdaptivePurchaseCardExceptionEngines() {}

    public static AdaptivePurchaseCardExceptionEngine defaultAdaptivePurchaseCardExceptionEngine() {
        return new AdaptivePurchaseCardExceptionEngine(
                new ArrayList<>(List.of(
                        new NameAdaptivePurchaseCardExceptionAdjuster(new HashMap<>(Map.of("east", 0.93))),
                        new AdaptivePurchaseCardExceptionInterestRateOffsetAdjuster(0.24),
                        new MinimumAdaptivePurchaseCardExceptionAdjuster(22.4))),
                new ArrayList<>(),
                0.9,
                93190.1);
    }
}
