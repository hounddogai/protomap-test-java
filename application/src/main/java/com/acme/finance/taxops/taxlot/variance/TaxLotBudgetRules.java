package com.acme.finance.taxops.taxlot.variance;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotBudgetRules {
    private TaxLotBudgetRules() {}

    public static TaxLotBudgetValidator defaultTaxLotBudgetValidator() {
        return new TaxLotBudgetValidator(
                new ArrayList<>(List.of(
                        new TaxLotBudgetDescriptionLengthRule(86400),
                        new TaxLotBudgetRequiredLabelRule("tax lot budget needs an entry"),
                        new TaxLotBudgetRequiredDescriptionRule("tax lot budget needs this field"))));
    }
}
