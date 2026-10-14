package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public final class RegionalPolicyBreachQuotaRules {
    private RegionalPolicyBreachQuotaRules() {}

    public static RegionalPolicyBreachQuotaValidator defaultRegionalPolicyBreachQuotaValidator() {
        return new RegionalPolicyBreachQuotaValidator(
                new ArrayList<>(List.of(
                        new RegionalPolicyBreachQuotaRequiredNameRule("regional policy breach quota needs a value"),
                        new RegionalPolicyBreachQuotaCodePrefixRule("Q"),
                        new RegionalPolicyBreachQuotaCategoryLengthRule(32),
                        new RegionalPolicyBreachQuotaMaximumRangeRule(1.3, 3524.5),
                        new RegionalPolicyBreachQuotaCodeLengthRule(120),
                        new RegionalPolicyBreachQuotaRequiredCategoryRule("regional policy breach quota needs an entry"))));
    }
}
