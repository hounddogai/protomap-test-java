package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAccrualAdjustmentRules {
    private LegacyAccrualAdjustmentRules() {}

    public static LegacyAccrualAdjustmentValidator defaultLegacyAccrualAdjustmentValidator() {
        return new LegacyAccrualAdjustmentValidator(
                new ArrayList<>(List.of(
                        new LegacyAccrualAdjustmentAllowedTimezoneRule(new ArrayList<>(List.of("regional"))),
                        new LegacyAccrualAdjustmentFxRateRangeRule(9.8, 1097.1),
                        new LegacyAccrualAdjustmentSummaryLengthRule(16),
                        new LegacyAccrualAdjustmentTitleLengthRule(3600),
                        new LegacyAccrualAdjustmentNameLengthRule(86400))));
    }
}
