package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCashPositionOverrideRules {
    private BatchedCashPositionOverrideRules() {}

    public static BatchedCashPositionOverrideValidator defaultBatchedCashPositionOverrideValidator() {
        return new BatchedCashPositionOverrideValidator(
                new ArrayList<>(List.of(
                        new BatchedCashPositionOverrideVersionRangeRule(120, 3600),
                        new BatchedCashPositionOverrideCodePrefixRule("Q"),
                        new BatchedCashPositionOverrideRequiredCodeRule("batched cash position override needs this field"),
                        new BatchedCashPositionOverrideSegmentLengthRule(80),
                        new BatchedCashPositionOverrideCounterpartyLengthRule(16))));
    }
}
