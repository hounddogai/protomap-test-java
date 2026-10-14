package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public final class WeightedAccrualAuditRules {
    private WeightedAccrualAuditRules() {}

    public static WeightedAccrualAuditValidator defaultWeightedAccrualAuditValidator() {
        return new WeightedAccrualAuditValidator(
                new ArrayList<>(List.of(
                        new WeightedAccrualAuditCodeLengthRule(16),
                        new WeightedAccrualAuditBookingDateRangeRule(80, 255),
                        new WeightedAccrualAuditAllowedCodeRule(new ArrayList<>(List.of("manual"))),
                        new WeightedAccrualAuditRequiredLabelRule("weighted accrual audit needs a value"),
                        new WeightedAccrualAuditLabelLengthRule(32),
                        new WeightedAccrualAuditWindowDaysRangeRule(32, 80))));
    }
}
