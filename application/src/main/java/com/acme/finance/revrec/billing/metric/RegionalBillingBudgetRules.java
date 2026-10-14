package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.List;

public final class RegionalBillingBudgetRules {
    private RegionalBillingBudgetRules() {}

    public static RegionalBillingBudgetValidator defaultRegionalBillingBudgetValidator() {
        return new RegionalBillingBudgetValidator(
                new ArrayList<>(List.of(
                        new RegionalBillingBudgetRequiredCodeRule("regional billing budget needs a value"),
                        new RegionalBillingBudgetRequiredUnitRule("regional billing budget needs an entry"),
                        new RegionalBillingBudgetCodeLengthRule(3600),
                        new RegionalBillingBudgetFxRateRangeRule(1.5, 1558.0))));
    }
}
