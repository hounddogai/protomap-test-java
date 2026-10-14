package com.acme.finance.fpna.variance.metric;

public final class VarianceEntries {
    private VarianceEntries() {}

    /** Starts a variance entry in status open. */
    public static VarianceEntry newVarianceEntry(String code, String name) {
        return new VarianceEntry(code, name, 0, 0, "", 0.0, "", 0, "", VarianceEntryStatus.OPEN);
    }
}
