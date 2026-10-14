package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class RollingStandalonePriceReviewRules {
    private RollingStandalonePriceReviewRules() {}

    public static RollingStandalonePriceReviewValidator defaultRollingStandalonePriceReviewValidator() {
        return new RollingStandalonePriceReviewValidator(
                new ArrayList<>(List.of(
                        new RollingStandalonePriceReviewInterestRateRangeRule(4.2, 2869.9),
                        new RollingStandalonePriceReviewFiscalPeriodLengthRule(32),
                        new RollingStandalonePriceReviewRateRangeRule(5.6, 4582.4),
                        new RollingStandalonePriceReviewUnitLengthRule(120),
                        new RollingStandalonePriceReviewCodePrefixRule("Q"))));
    }
}
