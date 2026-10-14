package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public final class RatingRequestRules {
    private RatingRequestRules() {}

    public static RatingRequestValidator defaultRatingRequestValidator() {
        return new RatingRequestValidator(
                new ArrayList<>(List.of(
                        new RatingRequestInvoiceRefLengthRule(64),
                        new RatingRequestRequiredInvoiceRefRule("rating request needs this field"),
                        new RatingRequestCodePrefixRule("OPS"),
                        new RatingRequestRequiredLabelRule("rating request needs an entry"))));
    }
}
