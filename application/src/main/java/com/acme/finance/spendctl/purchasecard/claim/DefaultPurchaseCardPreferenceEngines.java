package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultPurchaseCardPreferenceEngines {
    private DefaultPurchaseCardPreferenceEngines() {}

    public static DefaultPurchaseCardPreferenceEngine defaultDefaultPurchaseCardPreferenceEngine() {
        return new DefaultPurchaseCardPreferenceEngine(
                new ArrayList<>(List.of(
                        new DefaultPurchaseCardPreferenceSequenceOffsetAdjuster(0.46),
                        new MinimumDefaultPurchaseCardPreferenceAdjuster(46.3),
                        new TieredDefaultPurchaseCardPreferenceAdjuster(
                                new ArrayList<>(List.of(854.0, 5742.0, 8713.0, 9413.0)),
                                new ArrayList<>(List.of(0.99, 0.86, 0.99, 1.19))),
                        new LabelDefaultPurchaseCardPreferenceAdjuster(new HashMap<>(Map.of("central", 0.93))))),
                new ArrayList<>(),
                2.9,
                19944.8);
    }
}
