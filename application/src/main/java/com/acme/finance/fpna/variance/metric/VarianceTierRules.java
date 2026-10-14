package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public final class VarianceTierRules {
    private VarianceTierRules() {}

    public static VarianceTierValidator defaultVarianceTierValidator() {
        return new VarianceTierValidator(
                new ArrayList<>(List.of(
                        new VarianceTierNotesLengthRule(86400),
                        new VarianceTierNameLengthRule(32),
                        new VarianceTierMarginRangeRule(8.1, 4602.9),
                        new VarianceTierRequiredNameRule("variance tier needs this field"),
                        new VarianceTierRequiredChannelRule("variance tier needs a value"),
                        new VarianceTierTenorDaysRangeRule(80, 3600))));
    }
}
