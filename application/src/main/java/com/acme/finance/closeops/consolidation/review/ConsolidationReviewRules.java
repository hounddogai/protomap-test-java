package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationReviewRules {
    private ConsolidationReviewRules() {}

    public static ConsolidationReviewValidator defaultConsolidationReviewValidator() {
        return new ConsolidationReviewValidator(
                new ArrayList<>(List.of(
                        new ConsolidationReviewExposureRangeRule(0.1, 1182.9),
                        new ConsolidationReviewNameLengthRule(1000),
                        new ConsolidationReviewEntityCodeLengthRule(80),
                        new ConsolidationReviewCodeLengthRule(16))));
    }
}
