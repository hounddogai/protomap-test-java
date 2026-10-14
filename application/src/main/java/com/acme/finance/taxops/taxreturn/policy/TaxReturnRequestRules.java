package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnRequestRules {
    private TaxReturnRequestRules() {}

    public static TaxReturnRequestValidator defaultTaxReturnRequestValidator() {
        return new TaxReturnRequestValidator(
                new ArrayList<>(List.of(
                        new TaxReturnRequestRequiredTitleRule("tax return request needs a value"),
                        new TaxReturnRequestQuantityRangeRule(80, 3600),
                        new TaxReturnRequestCodeLengthRule(80),
                        new TaxReturnRequestCategoryLengthRule(16))));
    }
}
