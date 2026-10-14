package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public final class RatingReservationRules {
    private RatingReservationRules() {}

    public static RatingReservationValidator defaultRatingReservationValidator() {
        return new RatingReservationValidator(
                new ArrayList<>(List.of(
                        new RatingReservationCodeLengthRule(120),
                        new RatingReservationRequiredDescriptionRule("rating reservation needs a value"),
                        new RatingReservationTaxRateRangeRule(5.2, 3076.6),
                        new RatingReservationTitleLengthRule(1000),
                        new RatingReservationAllowedExternalRefRule(new ArrayList<>()))));
    }
}
