package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;

public final class FallbackTaxLotBudgetRules {
    private FallbackTaxLotBudgetRules() {}

    public static FallbackTaxLotBudgetValidator defaultFallbackTaxLotBudgetValidator() {
        return new FallbackTaxLotBudgetValidator(
                new ArrayList<>(List.of(
                        new FallbackTaxLotBudgetFxRateRangeRule(0.4, 4671.9),
                        new FallbackTaxLotBudgetCodePrefixRule("REF"),
                        new FallbackTaxLotBudgetDescriptionLengthRule(16),
                        new FallbackTaxLotBudgetRequiredCodeRule("fallback tax lot budget needs this field"))));
    }
}
