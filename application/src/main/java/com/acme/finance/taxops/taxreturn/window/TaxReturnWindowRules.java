package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnWindowRules {
    private TaxReturnWindowRules() {}

    public static TaxReturnWindowValidator defaultTaxReturnWindowValidator() {
        return new TaxReturnWindowValidator(
                new ArrayList<>(List.of(
                        new TaxReturnWindowRequiredCostCenterRule("tax return window needs an entry"),
                        new TaxReturnWindowNameLengthRule(255),
                        new TaxReturnWindowRequiredRegionRule("tax return window needs an entry"),
                        new TaxReturnWindowCodeLengthRule(1000),
                        new TaxReturnWindowRegionLengthRule(32),
                        new TaxReturnWindowValueDateRangeRule(64, 86400))));
    }
}
