package com.acme.finance.fpna.variance.notice;

public final class DefaultVarianceEntries {
    private DefaultVarianceEntries() {}

    /** Starts a default variance entry in status requested. */
    public static DefaultVarianceEntry newDefaultVarianceEntry(String code, String title) {
        return new DefaultVarianceEntry(
                code,
                title,
                0.0,
                0,
                "",
                0,
                "",
                "",
                0.0,
                0.0,
                "",
                DefaultVarianceEntryStatus.REQUESTED);
    }
}
