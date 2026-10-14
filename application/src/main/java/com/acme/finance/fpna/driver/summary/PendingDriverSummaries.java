package com.acme.finance.fpna.driver.summary;

import java.util.HashMap;

public final class PendingDriverSummaries {
    private PendingDriverSummaries() {}

    /** Starts a pending driver summary in status open. */
    public static PendingDriverSummary newPendingDriverSummary(String code, String name) {
        return new PendingDriverSummary(code, name, new HashMap<>(), 0, 0.0, "", PendingDriverSummaryStatus.OPEN);
    }
}
