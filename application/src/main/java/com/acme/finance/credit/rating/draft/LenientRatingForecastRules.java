package com.acme.finance.credit.rating.draft;

import java.util.ArrayList;
import java.util.List;

public final class LenientRatingForecastRules {
    private LenientRatingForecastRules() {}

    public static LenientRatingForecastValidator defaultLenientRatingForecastValidator() {
        return new LenientRatingForecastValidator(
                new ArrayList<>(List.of(
                        new LenientRatingForecastQuantityRangeRule(80, 120),
                        new LenientRatingForecastRequiredCodeRule("lenient rating forecast needs this field"),
                        new LenientRatingForecastCodeLengthRule(80))));
    }
}
