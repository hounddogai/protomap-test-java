package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public final class PendingExposureBudgetRules {
    private PendingExposureBudgetRules() {}

    public static PendingExposureBudgetValidator defaultPendingExposureBudgetValidator() {
        return new PendingExposureBudgetValidator(
                new ArrayList<>(List.of(
                        new PendingExposureBudgetOwnerIdLengthRule(3600),
                        new PendingExposureBudgetCodePrefixRule("REF"),
                        new PendingExposureBudgetQuantityRangeRule(16, 80),
                        new PendingExposureBudgetTitleLengthRule(32),
                        new PendingExposureBudgetDurationMinutesRangeRule(16, 80))));
    }
}
