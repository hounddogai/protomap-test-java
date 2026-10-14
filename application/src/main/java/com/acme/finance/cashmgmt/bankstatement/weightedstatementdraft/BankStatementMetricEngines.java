package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementMetricEngines {
    private BankStatementMetricEngines() {}

    public static BankStatementMetricEngine defaultBankStatementMetricEngine() {
        return new BankStatementMetricEngine(
                new ArrayList<>(List.of(
                        new TieredBankStatementMetricAdjuster(
                                new ArrayList<>(List.of(2987.0, 7389.0)),
                                new ArrayList<>(List.of(0.83, 1.2))),
                        new CapBankStatementMetricAdjuster(48042.0),
                        new MinimumBankStatementMetricAdjuster(41.3),
                        new NameBankStatementMetricAdjuster(new HashMap<>(Map.of("north", 0.72, "retail", 1.0, "east", 1.15))))),
                new ArrayList<>(),
                0.6,
                35854.3);
    }
}
