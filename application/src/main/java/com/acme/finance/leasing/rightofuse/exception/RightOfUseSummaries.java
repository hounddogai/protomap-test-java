package com.acme.finance.leasing.rightofuse.exception;

public final class RightOfUseSummaries {
    private RightOfUseSummaries() {}

    /** Starts a right of use summary in status created. */
    public static RightOfUseSummary newRightOfUseSummary(String code, String name) {
        return new RightOfUseSummary(code, name, 0.0, "", false, "", RightOfUseSummaryStatus.CREATED);
    }
}
