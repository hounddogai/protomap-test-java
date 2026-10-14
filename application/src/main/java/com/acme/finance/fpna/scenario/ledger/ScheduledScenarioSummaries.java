package com.acme.finance.fpna.scenario.ledger;

import java.util.HashMap;

public final class ScheduledScenarioSummaries {
    private ScheduledScenarioSummaries() {}

    /** Starts a scheduled scenario summary in status planned. */
    public static ScheduledScenarioSummary newScheduledScenarioSummary(String code, String title) {
        return new ScheduledScenarioSummary(
                code,
                title,
                0,
                0.0,
                0,
                false,
                0.0,
                "",
                0,
                new HashMap<>(),
                ScheduledScenarioSummaryStatus.PLANNED);
    }
}
