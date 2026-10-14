package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public final class DefaultTaxReturnRequestRules {
    private DefaultTaxReturnRequestRules() {}

    public static DefaultTaxReturnRequestValidator defaultDefaultTaxReturnRequestValidator() {
        return new DefaultTaxReturnRequestValidator(
                new ArrayList<>(List.of(
                        new DefaultTaxReturnRequestRequiredCodeRule("default tax return request needs this field"),
                        new DefaultTaxReturnRequestRequiredLocaleRule("default tax return request needs an entry"),
                        new DefaultTaxReturnRequestLabelLengthRule(16),
                        new DefaultTaxReturnRequestDurationMinutesRangeRule(32, 1000))));
    }
}
