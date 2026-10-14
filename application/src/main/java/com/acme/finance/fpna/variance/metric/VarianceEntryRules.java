package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public final class VarianceEntryRules {
    private VarianceEntryRules() {}

    public static VarianceEntryValidator defaultVarianceEntryValidator() {
        return new VarianceEntryValidator(
                new ArrayList<>(List.of(
                        new VarianceEntrySourceLengthRule(64),
                        new VarianceEntryRequiredSourceRule("variance entry needs a value"),
                        new VarianceEntryRevisionRangeRule(16, 80),
                        new VarianceEntryRequiredNameRule("variance entry needs an entry"))));
    }
}
