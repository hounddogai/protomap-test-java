package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class FallbackReconciliationAdjustmentRules {
    private FallbackReconciliationAdjustmentRules() {}

    public static FallbackReconciliationAdjustmentValidator defaultFallbackReconciliationAdjustmentValidator() {
        return new FallbackReconciliationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new FallbackReconciliationAdjustmentAllowedChannelRule(new ArrayList<>()),
                        new FallbackReconciliationAdjustmentCodeLengthRule(120),
                        new FallbackReconciliationAdjustmentContactEmailLengthRule(16),
                        new FallbackReconciliationAdjustmentExternalRefLengthRule(86400),
                        new FallbackReconciliationAdjustmentRequiredLabelRule(
                                "fallback reconciliation adjustment needs a value"),
                        new FallbackReconciliationAdjustmentRequiredContactEmailRule(
                                "fallback reconciliation adjustment needs a value"))));
    }
}
