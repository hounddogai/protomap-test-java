package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public final class DefaultForecastReviewRules {
    private DefaultForecastReviewRules() {}

    public static DefaultForecastReviewValidator defaultDefaultForecastReviewValidator() {
        return new DefaultForecastReviewValidator(
                new ArrayList<>(List.of(
                        new DefaultForecastReviewRequiredTitleRule("default forecast review needs an entry"),
                        new DefaultForecastReviewMarginRangeRule(8.2, 4780.1),
                        new DefaultForecastReviewRequiredExternalRefRule("default forecast review needs this field"),
                        new DefaultForecastReviewTitleLengthRule(86400),
                        new DefaultForecastReviewApprovalLimitRangeRule(9.0, 4971.0))));
    }
}
