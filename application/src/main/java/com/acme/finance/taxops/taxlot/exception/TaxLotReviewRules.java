package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotReviewRules {
    private TaxLotReviewRules() {}

    public static TaxLotReviewValidator defaultTaxLotReviewValidator() {
        return new TaxLotReviewValidator(
                new ArrayList<>(List.of(
                        new TaxLotReviewGraceDaysRangeRule(32, 1000),
                        new TaxLotReviewPinnedGuardRule(16),
                        new TaxLotReviewCodeLengthRule(32),
                        new TaxLotReviewRequiredCurrencyRule("tax lot review needs this field"))));
    }
}
