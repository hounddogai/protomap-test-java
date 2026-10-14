package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class WeightedNavExceptionRules {
    private WeightedNavExceptionRules() {}

    public static WeightedNavExceptionValidator defaultWeightedNavExceptionValidator() {
        return new WeightedNavExceptionValidator(
                new ArrayList<>(List.of(
                        new WeightedNavExceptionLabelLengthRule(64),
                        new WeightedNavExceptionLocaleLengthRule(86400),
                        new WeightedNavExceptionScoreRangeRule(5.0, 2558.1),
                        new WeightedNavExceptionRequiredCodeRule("weighted nav exception needs this field"),
                        new WeightedNavExceptionTagsLimitRule(86400, new ArrayList<>(List.of("strict", "legacy", "capped"))),
                        new WeightedNavExceptionRequiredLocaleRule("weighted nav exception needs a value"))));
    }
}
