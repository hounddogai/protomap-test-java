package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionBaselineRules {
    private CashPositionBaselineRules() {}

    public static CashPositionBaselineValidator defaultCashPositionBaselineValidator() {
        return new CashPositionBaselineValidator(
                new ArrayList<>(List.of(
                        new CashPositionBaselineRequiredCountryRule("cash position baseline needs an entry"),
                        new CashPositionBaselineOwnerIdLengthRule(80),
                        new CashPositionBaselineCodeLengthRule(255),
                        new CashPositionBaselineAllowedNameRule(new ArrayList<>(List.of("global", "default"))))));
    }
}
