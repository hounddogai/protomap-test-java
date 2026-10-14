package com.acme.finance.fpna.scenario.ledger;

import java.util.HashMap;

public final class CappedScenarioSummaries {
    private CappedScenarioSummaries() {}

    /** Starts a capped scenario summary in status open. */
    public static CappedScenarioSummary newCappedScenarioSummary(String code, String name) {
        return new CappedScenarioSummary(
                code,
                name,
                0,
                false,
                "",
                "",
                "",
                new HashMap<>(),
                0,
                "",
                CappedScenarioSummaryStatus.OPEN);
    }
}
