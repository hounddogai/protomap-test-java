package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCreditLineBudgetRules {
    private DefaultCreditLineBudgetRules() {}

    public static DefaultCreditLineBudgetValidator defaultDefaultCreditLineBudgetValidator() {
        return new DefaultCreditLineBudgetValidator(
                new ArrayList<>(List.of(
                        new DefaultCreditLineBudgetAmountRangeRule(5.9, 2104.5),
                        new DefaultCreditLineBudgetCodePrefixRule("OPS"),
                        new DefaultCreditLineBudgetRequiredNameRule("default credit line budget needs this field"))));
    }
}
