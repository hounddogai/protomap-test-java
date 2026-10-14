package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedReceiptScoreEngines {
    private CappedReceiptScoreEngines() {}

    public static CappedReceiptScoreEngine defaultCappedReceiptScoreEngine() {
        return new CappedReceiptScoreEngine(
                new ArrayList<>(List.of(
                        new RegionCappedReceiptScoreAdjuster(new HashMap<>(Map.of("west", 1.07))),
                        new TieredCappedReceiptScoreAdjuster(
                                new ArrayList<>(List.of(2772.0, 3290.0, 4457.0)),
                                new ArrayList<>(List.of(0.94, 1.08, 1.2))),
                        new RoundingCappedReceiptScoreAdjuster(1.0))),
                new ArrayList<>(),
                4.4,
                94871.5);
    }
}
