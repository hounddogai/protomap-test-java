package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.List;

public final class RatingAgreementRules {
    private RatingAgreementRules() {}

    public static RatingAgreementValidator defaultRatingAgreementValidator() {
        return new RatingAgreementValidator(
                new ArrayList<>(List.of(
                        new RatingAgreementNameLengthRule(64),
                        new RatingAgreementLedgerCodeLengthRule(3600),
                        new RatingAgreementRequiredLedgerCodeRule("rating agreement needs a value"))));
    }
}
