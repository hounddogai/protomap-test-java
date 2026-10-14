package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;

public final class CappedExposureBudgetRules {
    private CappedExposureBudgetRules() {}

    public static CappedExposureBudgetValidator defaultCappedExposureBudgetValidator() {
        return new CappedExposureBudgetValidator(
                new ArrayList<>(List.of(
                        new CappedExposureBudgetAllowedTitleRule(new ArrayList<>()),
                        new CappedExposureBudgetCodePrefixRule("OPS"),
                        new CappedExposureBudgetRequiredTitleRule("capped exposure budget needs a value"),
                        new CappedExposureBudgetUpdatedAtRangeRule(80, 80),
                        new CappedExposureBudgetCreatedAtRangeRule(32, 86400),
                        new CappedExposureBudgetRequiredCodeRule("capped exposure budget needs an entry"))));
    }
}
