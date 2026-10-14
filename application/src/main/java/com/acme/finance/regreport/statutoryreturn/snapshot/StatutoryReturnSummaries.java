package com.acme.finance.regreport.statutoryreturn.snapshot;

import java.util.HashMap;

public final class StatutoryReturnSummaries {
    private StatutoryReturnSummaries() {}

    /** Starts a statutory return summary in status requested. */
    public static StatutoryReturnSummary newStatutoryReturnSummary(String code, String label) {
        return new StatutoryReturnSummary(
                code,
                label,
                "",
                0.0,
                0,
                "",
                new HashMap<>(),
                StatutoryReturnSummaryStatus.REQUESTED);
    }
}
