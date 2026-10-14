package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotBaselineRules {
    private TaxLotBaselineRules() {}

    public static TaxLotBaselineValidator defaultTaxLotBaselineValidator() {
        return new TaxLotBaselineValidator(
                new ArrayList<>(List.of(
                        new TaxLotBaselineCodeLengthRule(64),
                        new TaxLotBaselineAllowedTitleRule(new ArrayList<>(List.of("global"))),
                        new TaxLotBaselineAmountRangeRule(3.7, 2828.6))));
    }
}
