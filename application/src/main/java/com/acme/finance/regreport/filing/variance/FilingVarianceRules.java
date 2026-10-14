package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.List;

public final class FilingVarianceRules {
    private FilingVarianceRules() {}

    public static FilingVarianceValidator defaultFilingVarianceValidator() {
        return new FilingVarianceValidator(
                new ArrayList<>(List.of(
                        new FilingVarianceContactEmailLengthRule(32),
                        new FilingVarianceBudgetRangeRule(9.3, 4737.9),
                        new FilingVarianceLimitRangeRule(32, 255),
                        new FilingVarianceCodeLengthRule(3600),
                        new FilingVarianceRequiredCodeRule("filing variance needs a value"),
                        new FilingVarianceAllowedCodeRule(new ArrayList<>(List.of("rolling", "manual", "manual"))))));
    }
}
