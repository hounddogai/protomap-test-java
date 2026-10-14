package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public final class RatingExceptionRules {
    private RatingExceptionRules() {}

    public static RatingExceptionValidator defaultRatingExceptionValidator() {
        return new RatingExceptionValidator(
                new ArrayList<>(List.of(
                        new RatingExceptionPrincipalRangeRule(3.7, 3364.4),
                        new RatingExceptionCostCenterLengthRule(86400),
                        new RatingExceptionLimitRangeRule(255, 86400),
                        new RatingExceptionUnitLengthRule(1000),
                        new RatingExceptionCodeLengthRule(86400),
                        new RatingExceptionGraceDaysRangeRule(64, 120))));
    }
}
