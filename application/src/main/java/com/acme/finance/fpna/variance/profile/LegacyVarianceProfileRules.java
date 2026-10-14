package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public final class LegacyVarianceProfileRules {
    private LegacyVarianceProfileRules() {}

    public static LegacyVarianceProfileValidator defaultLegacyVarianceProfileValidator() {
        return new LegacyVarianceProfileValidator(
                new ArrayList<>(List.of(
                        new LegacyVarianceProfileCounterpartyLengthRule(64),
                        new LegacyVarianceProfileSummaryLengthRule(16),
                        new LegacyVarianceProfileRequiredCounterpartyRule("legacy variance profile needs a value"),
                        new LegacyVarianceProfileCodeLengthRule(86400))));
    }
}
