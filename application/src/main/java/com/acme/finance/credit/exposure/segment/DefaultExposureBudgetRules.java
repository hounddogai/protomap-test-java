package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public final class DefaultExposureBudgetRules {
    private DefaultExposureBudgetRules() {}

    public static DefaultExposureBudgetValidator defaultDefaultExposureBudgetValidator() {
        return new DefaultExposureBudgetValidator(
                new ArrayList<>(List.of(
                        new DefaultExposureBudgetRequiredTimezoneRule("default exposure budget needs this field"),
                        new DefaultExposureBudgetCodeLengthRule(1000),
                        new DefaultExposureBudgetRequiredNameRule("default exposure budget needs an entry"),
                        new DefaultExposureBudgetRetriesRangeRule(80, 120))));
    }
}
