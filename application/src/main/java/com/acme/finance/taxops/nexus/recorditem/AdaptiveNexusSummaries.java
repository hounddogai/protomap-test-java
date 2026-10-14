package com.acme.finance.taxops.nexus.recorditem;

public final class AdaptiveNexusSummaries {
    private AdaptiveNexusSummaries() {}

    /** Starts a adaptive nexus summary in status requested. */
    public static AdaptiveNexusSummary newAdaptiveNexusSummary(String code, String title) {
        return new AdaptiveNexusSummary(
                code,
                title,
                0.0,
                "",
                0,
                "",
                0,
                0,
                0.0,
                "",
                AdaptiveNexusSummaryStatus.REQUESTED);
    }
}
