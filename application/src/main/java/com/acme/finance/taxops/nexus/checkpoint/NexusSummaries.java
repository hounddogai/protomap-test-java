package com.acme.finance.taxops.nexus.checkpoint;

public final class NexusSummaries {
    private NexusSummaries() {}

    /** Starts a nexus summary in status new. */
    public static NexusSummary newNexusSummary(String code, String name) {
        return new NexusSummary(code, name, 0, 0, "", "", 0, 0, "", 0, 0.0, NexusSummaryStatus.NEW);
    }
}
