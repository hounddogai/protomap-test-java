package com.acme.finance.credit.rating.group;

import java.util.ArrayList;

public final class RatingSummaries {
    private RatingSummaries() {}

    /** Starts a rating summary in status proposed. */
    public static RatingSummary newRatingSummary(String code, String label) {
        return new RatingSummary(code, label, "", "", 0.0, "", new ArrayList<>(), "", "", RatingSummaryStatus.PROPOSED);
    }
}
