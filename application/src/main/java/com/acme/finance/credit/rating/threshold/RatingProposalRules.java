package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;

public final class RatingProposalRules {
    private RatingProposalRules() {}

    public static RatingProposalValidator defaultRatingProposalValidator() {
        return new RatingProposalValidator(
                new ArrayList<>(List.of(
                        new RatingProposalNameLengthRule(64),
                        new RatingProposalCodePrefixRule("REF"),
                        new RatingProposalQuantityRangeRule(255, 86400))));
    }
}
