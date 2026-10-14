package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnExceptionRules {
    private TaxReturnExceptionRules() {}

    public static TaxReturnExceptionValidator defaultTaxReturnExceptionValidator() {
        return new TaxReturnExceptionValidator(
                new ArrayList<>(List.of(
                        new TaxReturnExceptionRequiredCodeRule("tax return exception needs a value"),
                        new TaxReturnExceptionAllowedLocaleRule(new ArrayList<>()),
                        new TaxReturnExceptionTitleLengthRule(120),
                        new TaxReturnExceptionRequiredTitleRule("tax return exception needs a value"))));
    }
}
