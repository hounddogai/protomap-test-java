package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;

public final class FallbackReconciliationRequests {
    private FallbackReconciliationRequests() {}

    /** Starts a fallback reconciliation request in status open. */
    public static FallbackReconciliationRequest newFallbackReconciliationRequest(String code, String title) {
        return new FallbackReconciliationRequest(
                code,
                title,
                "",
                "",
                new ArrayList<>(),
                0.0,
                0,
                0.0,
                0.0,
                "",
                FallbackReconciliationRequestStatus.OPEN);
    }
}
