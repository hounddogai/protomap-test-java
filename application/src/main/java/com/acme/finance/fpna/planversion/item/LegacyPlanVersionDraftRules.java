package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPlanVersionDraftRules {
    private LegacyPlanVersionDraftRules() {}

    public static LegacyPlanVersionDraftValidator defaultLegacyPlanVersionDraftValidator() {
        return new LegacyPlanVersionDraftValidator(
                new ArrayList<>(List.of(
                        new LegacyPlanVersionDraftExposureRangeRule(9.9, 4760.7),
                        new LegacyPlanVersionDraftRequiredLabelRule("legacy plan version draft needs this field"),
                        new LegacyPlanVersionDraftDiscountRangeRule(5.4, 519.0),
                        new LegacyPlanVersionDraftScoreRangeRule(5.5, 3284.5),
                        new LegacyPlanVersionDraftCodeLengthRule(120),
                        new LegacyPlanVersionDraftSegmentLengthRule(64))));
    }
}
