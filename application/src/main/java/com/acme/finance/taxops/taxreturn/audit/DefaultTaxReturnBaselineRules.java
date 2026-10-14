package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;

public final class DefaultTaxReturnBaselineRules {
    private DefaultTaxReturnBaselineRules() {}

    public static DefaultTaxReturnBaselineValidator defaultDefaultTaxReturnBaselineValidator() {
        return new DefaultTaxReturnBaselineValidator(
                new ArrayList<>(List.of(
                        new DefaultTaxReturnBaselineRequiredSourceRule("default tax return baseline needs an entry"),
                        new DefaultTaxReturnBaselineCodePrefixRule("ACM"),
                        new DefaultTaxReturnBaselineFloorValueRangeRule(6.3, 4532.0),
                        new DefaultTaxReturnBaselineLabelLengthRule(86400))));
    }
}
