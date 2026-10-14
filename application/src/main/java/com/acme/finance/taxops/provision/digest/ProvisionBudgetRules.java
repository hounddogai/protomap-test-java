package com.acme.finance.taxops.provision.digest;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionBudgetRules {
    private ProvisionBudgetRules() {}

    public static ProvisionBudgetValidator defaultProvisionBudgetValidator() {
        return new ProvisionBudgetValidator(
                new ArrayList<>(List.of(
                        new ProvisionBudgetRequiredCountryRule("provision budget needs an entry"),
                        new ProvisionBudgetNameLengthRule(32),
                        new ProvisionBudgetCreatedAtRangeRule(80, 1000),
                        new ProvisionBudgetAllowedSummaryRule(new ArrayList<>()),
                        new ProvisionBudgetCodePrefixRule("X"))));
    }
}
