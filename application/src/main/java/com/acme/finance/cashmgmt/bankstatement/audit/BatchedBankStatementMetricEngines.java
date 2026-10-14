package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedBankStatementMetricEngines {
    private BatchedBankStatementMetricEngines() {}

    public static BatchedBankStatementMetricEngine defaultBatchedBankStatementMetricEngine(Registry flags) {
        return new BatchedBankStatementMetricEngine(
                new ArrayList<>(List.of(
                        new PercentBatchedBankStatementMetricAdjuster(-12.8),
                        new BatchedBankStatementMetricAmountOffsetAdjuster(0.55),
                        new FlaggedBatchedBankStatementMetricAdjuster(flags, "batched-bank-statement-metric-batched", -6.6),
                        new UnitBatchedBankStatementMetricAdjuster(new HashMap<>(Map.of("retail", 0.8))),
                        new TieredBatchedBankStatementMetricAdjuster(
                                new ArrayList<>(List.of(5399.0, 6932.0)),
                                new ArrayList<>(List.of(0.98, 1.02))),
                        new CapBatchedBankStatementMetricAdjuster(30056.0))),
                new ArrayList<>(),
                1.1,
                14320.4);
    }
}
