package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public final class ManualPlanVersionReservationRules {
    private ManualPlanVersionReservationRules() {}

    public static ManualPlanVersionReservationValidator defaultManualPlanVersionReservationValidator() {
        return new ManualPlanVersionReservationValidator(
                new ArrayList<>(List.of(
                        new ManualPlanVersionReservationMarginRangeRule(8.5, 2778.8),
                        new ManualPlanVersionReservationMaximumRangeRule(3.5, 301.7),
                        new ManualPlanVersionReservationRequiredReviewerRule("manual plan version reservation needs this field"),
                        new ManualPlanVersionReservationTitleLengthRule(16),
                        new ManualPlanVersionReservationCreatedAtRangeRule(80, 120),
                        new ManualPlanVersionReservationExternalRefLengthRule(86400))));
    }
}
