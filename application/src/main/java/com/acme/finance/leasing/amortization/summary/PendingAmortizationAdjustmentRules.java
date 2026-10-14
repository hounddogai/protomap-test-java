package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.List;

public final class PendingAmortizationAdjustmentRules {
    private PendingAmortizationAdjustmentRules() {}

    public static PendingAmortizationAdjustmentValidator defaultPendingAmortizationAdjustmentValidator() {
        return new PendingAmortizationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new PendingAmortizationAdjustmentCodePrefixRule("OPS"),
                        new PendingAmortizationAdjustmentUpdatedAtRangeRule(64, 1000),
                        new PendingAmortizationAdjustmentAllowedCodeRule(new ArrayList<>(List.of("strict", "legacy", "legacy"))))));
    }
}
