package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceReviewRules {
    private StandalonePriceReviewRules() {}

    public static StandalonePriceReviewValidator defaultStandalonePriceReviewValidator() {
        return new StandalonePriceReviewValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceReviewAllowedLabelRule(new ArrayList<>(List.of("strict", "scheduled", "scheduled"))),
                        new StandalonePriceReviewRequiredRegionRule("standalone price review needs a value"),
                        new StandalonePriceReviewCodeLengthRule(80),
                        new StandalonePriceReviewPhoneLengthRule(16),
                        new StandalonePriceReviewLabelLengthRule(86400),
                        new StandalonePriceReviewRequiredLabelRule("standalone price review needs this field"))));
    }
}
