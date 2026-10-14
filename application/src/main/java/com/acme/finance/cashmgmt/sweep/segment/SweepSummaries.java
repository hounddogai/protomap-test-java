package com.acme.finance.cashmgmt.sweep.segment;

import java.util.ArrayList;

public final class SweepSummaries {
    private SweepSummaries() {}

    /** Starts a sweep summary in status proposed. */
    public static SweepSummary newSweepSummary(String code, String name) {
        return new SweepSummary(code, name, false, 0, 0, "", "", 0, new ArrayList<>(), 0, SweepSummaryStatus.PROPOSED);
    }
}
