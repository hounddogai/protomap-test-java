package com.acme.finance.fpna.variance.bundle;

public final class VarianceCycles {
    private VarianceCycles() {}

    /** Starts a variance cycle in status created. */
    public static VarianceCycle newVarianceCycle(String code, String title) {
        return new VarianceCycle(code, title, "", "", "", 0.0, 0.0, VarianceCycleStatus.CREATED);
    }
}
