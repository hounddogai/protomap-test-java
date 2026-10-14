package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotPlanRules {
    private TaxLotPlanRules() {}

    public static TaxLotPlanValidator defaultTaxLotPlanValidator() {
        return new TaxLotPlanValidator(
                new ArrayList<>(List.of(
                        new TaxLotPlanCodeLengthRule(64),
                        new TaxLotPlanCreatedAtRangeRule(64, 86400),
                        new TaxLotPlanCodePrefixRule("X"),
                        new TaxLotPlanRequiredCodeRule("tax lot plan needs a value"),
                        new TaxLotPlanAllowedCodeRule(new ArrayList<>(List.of("regional", "primary"))))));
    }
}
