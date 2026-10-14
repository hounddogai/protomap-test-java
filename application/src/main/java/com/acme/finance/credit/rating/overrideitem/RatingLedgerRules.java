package com.acme.finance.credit.rating.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class RatingLedgerRules {
    private RatingLedgerRules() {}

    public static RatingLedgerValidator defaultRatingLedgerValidator() {
        return new RatingLedgerValidator(
                new ArrayList<>(List.of(
                        new RatingLedgerCodePrefixRule("ACM"),
                        new RatingLedgerCodeLengthRule(32),
                        new RatingLedgerRequiredLabelRule("rating ledger needs this field"),
                        new RatingLedgerExposureRangeRule(9.9, 2688.4),
                        new RatingLedgerAllowedCodeRule(new ArrayList<>(List.of("default"))),
                        new RatingLedgerLabelLengthRule(86400))));
    }
}
