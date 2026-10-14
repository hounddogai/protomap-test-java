package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitQuotaRules {
    private SpendLimitQuotaRules() {}

    public static SpendLimitQuotaValidator defaultSpendLimitQuotaValidator() {
        return new SpendLimitQuotaValidator(
                new ArrayList<>(List.of(
                        new SpendLimitQuotaReviewerLengthRule(3600),
                        new SpendLimitQuotaRequiredNameRule("spend limit quota needs this field"),
                        new SpendLimitQuotaNameLengthRule(32))));
    }
}
