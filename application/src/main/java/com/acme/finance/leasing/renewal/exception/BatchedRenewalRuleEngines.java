package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedRenewalRuleEngines {
    private BatchedRenewalRuleEngines() {}

    public static BatchedRenewalRuleEngine defaultBatchedRenewalRuleEngine(Registry flags) {
        return new BatchedRenewalRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumBatchedRenewalRuleAdjuster(29.2),
                        new NameBatchedRenewalRuleAdjuster(new HashMap<>(Map.of("south", 0.82, "online", 1.04))),
                        new FlaggedBatchedRenewalRuleAdjuster(flags, "batched-renewal-rule-manual", -2.0),
                        new BatchedRenewalRuleEndsAtOffsetAdjuster(1.2),
                        new RoundingBatchedRenewalRuleAdjuster(5.0),
                        new PercentBatchedRenewalRuleAdjuster(13.2))),
                new ArrayList<>(),
                3.4,
                68284.7);
    }
}
