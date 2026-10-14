package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.HashMap;

public final class FallbackReconciliationAdjustments {
    private FallbackReconciliationAdjustments() {}

    /** Starts a fallback reconciliation adjustment in status planned. */
    public static FallbackReconciliationAdjustment newFallbackReconciliationAdjustment(String code, String label) {
        return new FallbackReconciliationAdjustment(
                code,
                label,
                0.0,
                "",
                0.0,
                0,
                false,
                "",
                new HashMap<>(),
                "",
                false,
                FallbackReconciliationAdjustmentStatus.PLANNED);
    }
}
