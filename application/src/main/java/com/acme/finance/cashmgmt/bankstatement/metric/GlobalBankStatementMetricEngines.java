package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalBankStatementMetricEngines {
    private GlobalBankStatementMetricEngines() {}

    public static GlobalBankStatementMetricEngine defaultGlobalBankStatementMetricEngine() {
        return new GlobalBankStatementMetricEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalBankStatementMetricAdjuster(39.0),
                        new TieredGlobalBankStatementMetricAdjuster(
                                new ArrayList<>(List.of(1543.0, 4532.0, 6301.0, 7889.0)),
                                new ArrayList<>(List.of(1.15, 1.15, 0.98, 0.85))),
                        new UnitGlobalBankStatementMetricAdjuster(new HashMap<>(Map.of("online", 1.26, "east", 1.35))))),
                new ArrayList<>(),
                0.5,
                36049.0);
    }
}
