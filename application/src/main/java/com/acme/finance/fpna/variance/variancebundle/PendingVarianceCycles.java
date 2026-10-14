package com.acme.finance.fpna.variance.variancebundle;

public final class PendingVarianceCycles {
    private PendingVarianceCycles() {}

    /** Starts a pending variance cycle in status requested. */
    public static PendingVarianceCycle newPendingVarianceCycle(String code, String title) {
        return new PendingVarianceCycle(code, title, "", 0.0, 0.0, 0, PendingVarianceCycleStatus.REQUESTED);
    }
}
