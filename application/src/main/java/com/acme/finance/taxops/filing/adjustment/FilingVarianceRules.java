package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class FilingVarianceRules {
    private FilingVarianceRules() {}

    public static FilingVarianceValidator defaultFilingVarianceValidator() {
        return new FilingVarianceValidator(
                new ArrayList<>(List.of(
                        new FilingVarianceTitleLengthRule(64),
                        new FilingVarianceRequiredLocaleRule("filing variance needs this field"),
                        new FilingVarianceFxRateRangeRule(2.3, 1258.7),
                        new FilingVarianceCodePrefixRule("OPS"),
                        new FilingVarianceRequiredCodeRule("filing variance needs this field"),
                        new FilingVarianceLocaleLengthRule(120))));
    }
}
