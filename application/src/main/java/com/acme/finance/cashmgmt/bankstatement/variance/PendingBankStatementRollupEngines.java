package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingBankStatementRollupEngines {
    private PendingBankStatementRollupEngines() {}

    public static PendingBankStatementRollupEngine defaultPendingBankStatementRollupEngine() {
        return new PendingBankStatementRollupEngine(
                new ArrayList<>(List.of(
                        new PendingBankStatementRollupCostOffsetAdjuster(1.63),
                        new PercentPendingBankStatementRollupAdjuster(-24.1),
                        new TieredPendingBankStatementRollupAdjuster(
                                new ArrayList<>(List.of(3974.0, 4324.0, 4500.0)),
                                new ArrayList<>(List.of(0.9, 0.84, 1.16))),
                        new LabelPendingBankStatementRollupAdjuster(new HashMap<>(Map.of("south", 1.17, "online", 0.78))),
                        new MinimumPendingBankStatementRollupAdjuster(16.0))),
                new ArrayList<>(),
                2.7,
                43384.1);
    }
}
