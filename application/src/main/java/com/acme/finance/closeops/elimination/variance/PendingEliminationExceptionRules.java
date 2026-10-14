package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public final class PendingEliminationExceptionRules {
    private PendingEliminationExceptionRules() {}

    public static PendingEliminationExceptionValidator defaultPendingEliminationExceptionValidator() {
        return new PendingEliminationExceptionValidator(
                new ArrayList<>(List.of(
                        new PendingEliminationExceptionBatchSizeRangeRule(80, 80),
                        new PendingEliminationExceptionAllowedTitleRule(
                                new ArrayList<>(List.of("seasonal", "tiered", "manual"))),
                        new PendingEliminationExceptionRequiredFiscalPeriodRule("pending elimination exception needs a value"),
                        new PendingEliminationExceptionPriorityRangeRule(16, 64),
                        new PendingEliminationExceptionCodePrefixRule("OPS"))));
    }
}
