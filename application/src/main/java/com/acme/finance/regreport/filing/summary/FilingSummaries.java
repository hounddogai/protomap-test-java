package com.acme.finance.regreport.filing.summary;

public final class FilingSummaries {
    private FilingSummaries() {}

    /** Starts a filing summary in status new. */
    public static FilingSummary newFilingSummary(String code, String name) {
        return new FilingSummary(code, name, "", 0, 0.0, "", FilingSummaryStatus.NEW);
    }
}
