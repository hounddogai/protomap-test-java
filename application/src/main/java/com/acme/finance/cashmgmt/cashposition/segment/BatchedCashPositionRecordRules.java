package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCashPositionRecordRules {
    private BatchedCashPositionRecordRules() {}

    public static BatchedCashPositionRecordValidator defaultBatchedCashPositionRecordValidator() {
        return new BatchedCashPositionRecordValidator(
                new ArrayList<>(List.of(
                        new BatchedCashPositionRecordQuantityRangeRule(120, 1000),
                        new BatchedCashPositionRecordNotesLengthRule(86400),
                        new BatchedCashPositionRecordRequiredCodeRule("batched cash position record needs an entry"),
                        new BatchedCashPositionRecordTagsLimitRule(255, new ArrayList<>(List.of("tiered", "capped", "manual"))),
                        new BatchedCashPositionRecordRequiredTitleRule("batched cash position record needs a value"))));
    }
}
