package com.acme.finance.closeops.consolidation.quota;

public final class ConsolidationSummaries {
    private ConsolidationSummaries() {}

    /** Starts a consolidation summary in status requested. */
    public static ConsolidationSummary newConsolidationSummary(String code, String label) {
        return new ConsolidationSummary(
                code,
                label,
                0.0,
                "",
                0,
                false,
                0,
                "",
                0.0,
                0,
                0,
                ConsolidationSummaryStatus.REQUESTED);
    }
}
