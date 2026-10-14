package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public final class NavBudgetRules {
    private NavBudgetRules() {}

    public static NavBudgetValidator defaultNavBudgetValidator() {
        return new NavBudgetValidator(
                new ArrayList<>(List.of(
                        new NavBudgetCodeLengthRule(3600),
                        new NavBudgetAllowedCodeRule(new ArrayList<>()),
                        new NavBudgetFloorValueRangeRule(7.6, 3586.3),
                        new NavBudgetEndsAtRangeRule(80, 120),
                        new NavBudgetWindowRule(86400),
                        new NavBudgetCodePrefixRule("REF"))));
    }
}
