package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public final class DriverReviewRules {
    private DriverReviewRules() {}

    public static DriverReviewValidator defaultDriverReviewValidator() {
        return new DriverReviewValidator(
                new ArrayList<>(List.of(
                        new DriverReviewRequiredCodeRule("driver review needs an entry"),
                        new DriverReviewCeilingRangeRule(3.1, 422.3),
                        new DriverReviewRequiredEntityCodeRule("driver review needs this field"),
                        new DriverReviewAmountRangeRule(2.8, 4883.1),
                        new DriverReviewRequiredLabelRule("driver review needs a value"),
                        new DriverReviewCodeLengthRule(64))));
    }
}
