package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotRuleEngines {
    private TaxLotRuleEngines() {}

    public static TaxLotRuleEngine defaultTaxLotRuleEngine() {
        return new TaxLotRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumTaxLotRuleAdjuster(30.8),
                        new PercentTaxLotRuleAdjuster(-17.2),
                        new TieredTaxLotRuleAdjuster(
                                new ArrayList<>(List.of(731.0, 3151.0, 8154.0)),
                                new ArrayList<>(List.of(1.17, 0.84, 0.8))))),
                new ArrayList<>(),
                2.7,
                7286.3);
    }
}
