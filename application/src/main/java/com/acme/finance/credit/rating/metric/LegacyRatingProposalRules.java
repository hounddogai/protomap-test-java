package com.acme.finance.credit.rating.metric;

import java.util.ArrayList;
import java.util.List;

public final class LegacyRatingProposalRules {
    private LegacyRatingProposalRules() {}

    public static LegacyRatingProposalValidator defaultLegacyRatingProposalValidator() {
        return new LegacyRatingProposalValidator(
                new ArrayList<>(List.of(
                        new LegacyRatingProposalRequiredCodeRule("legacy rating proposal needs an entry"),
                        new LegacyRatingProposalCodeLengthRule(3600),
                        new LegacyRatingProposalCodePrefixRule("REF"),
                        new LegacyRatingProposalRequiredUnitRule("legacy rating proposal needs a value"),
                        new LegacyRatingProposalAllowedNameRule(new ArrayList<>()))));
    }
}
