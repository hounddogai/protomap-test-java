package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.ArrayList;
import java.util.List;

public final class TieredWithholdingReviewRules {
    private TieredWithholdingReviewRules() {}

    public static TieredWithholdingReviewValidator defaultTieredWithholdingReviewValidator() {
        return new TieredWithholdingReviewValidator(
                new ArrayList<>(List.of(
                        new TieredWithholdingReviewAllowedCodeRule(new ArrayList<>()),
                        new TieredWithholdingReviewTaxRateRangeRule(3.6, 2917.9),
                        new TieredWithholdingReviewRequiredCodeRule("tiered withholding review needs this field"))));
    }
}
