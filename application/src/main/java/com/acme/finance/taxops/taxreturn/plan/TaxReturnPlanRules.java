package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnPlanRules {
    private TaxReturnPlanRules() {}

    public static TaxReturnPlanValidator defaultTaxReturnPlanValidator() {
        return new TaxReturnPlanValidator(
                new ArrayList<>(List.of(
                        new TaxReturnPlanAllowedPhoneRule(new ArrayList<>(List.of("global", "regional"))),
                        new TaxReturnPlanRequiredTitleRule("tax return plan needs this field"),
                        new TaxReturnPlanCodeLengthRule(86400))));
    }
}
