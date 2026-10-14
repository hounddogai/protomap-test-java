package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class ManualStandalonePriceRuleEngines {
    private ManualStandalonePriceRuleEngines() {}

    public static ManualStandalonePriceRuleEngine defaultManualStandalonePriceRuleEngine() {
        return new ManualStandalonePriceRuleEngine(
                new ArrayList<>(List.of(
                        new TieredManualStandalonePriceRuleAdjuster(
                                new ArrayList<>(List.of(2485.0, 6569.0, 7777.0, 7800.0)),
                                new ArrayList<>(List.of(1.16, 1.13, 1.13, 0.93))),
                        new ManualStandalonePriceRuleQuantityOffsetAdjuster(1.58),
                        new RoundingManualStandalonePriceRuleAdjuster(0.25))),
                new ArrayList<>(),
                1.6,
                32599.5);
    }
}
