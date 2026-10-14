package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCashPositionRequestRules {
    private BatchedCashPositionRequestRules() {}

    public static BatchedCashPositionRequestValidator defaultBatchedCashPositionRequestValidator() {
        return new BatchedCashPositionRequestValidator(
                new ArrayList<>(List.of(
                        new BatchedCashPositionRequestAllowedNameRule(new ArrayList<>(List.of("legacy", "pending"))),
                        new BatchedCashPositionRequestCodeLengthRule(120),
                        new BatchedCashPositionRequestRequiredCurrencyRule("batched cash position request needs this field"),
                        new BatchedCashPositionRequestLedgerCodeLengthRule(1000),
                        new BatchedCashPositionRequestVisibleGuardRule(64))));
    }
}
