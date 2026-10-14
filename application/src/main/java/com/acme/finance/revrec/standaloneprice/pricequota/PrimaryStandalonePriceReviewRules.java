package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryStandalonePriceReviewRules {
    private PrimaryStandalonePriceReviewRules() {}

    public static PrimaryStandalonePriceReviewValidator defaultPrimaryStandalonePriceReviewValidator() {
        return new PrimaryStandalonePriceReviewValidator(
                new ArrayList<>(List.of(
                        new PrimaryStandalonePriceReviewLedgerCodeLengthRule(86400),
                        new PrimaryStandalonePriceReviewDurationMinutesRangeRule(16, 80),
                        new PrimaryStandalonePriceReviewRequiredCodeRule("primary standalone price review needs an entry"),
                        new PrimaryStandalonePriceReviewRatioRangeRule(3.0, 157.5),
                        new PrimaryStandalonePriceReviewLabelLengthRule(3600))));
    }
}
