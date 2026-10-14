package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCashPositionAllocationRules {
    private BatchedCashPositionAllocationRules() {}

    public static BatchedCashPositionAllocationValidator defaultBatchedCashPositionAllocationValidator() {
        return new BatchedCashPositionAllocationValidator(
                new ArrayList<>(List.of(
                        new BatchedCashPositionAllocationCounterpartyLengthRule(80),
                        new BatchedCashPositionAllocationRequiredTitleRule("batched cash position allocation needs an entry"),
                        new BatchedCashPositionAllocationCodeLengthRule(16),
                        new BatchedCashPositionAllocationTitleLengthRule(64),
                        new BatchedCashPositionAllocationAllowedCodeRule(new ArrayList<>()))));
    }
}
