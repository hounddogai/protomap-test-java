package com.acme.finance.revrec.schedule.schedulesummary;

public final class LenientScheduleSummaries {
    private LenientScheduleSummaries() {}

    /** Starts a lenient schedule summary in status planned. */
    public static LenientScheduleSummary newLenientScheduleSummary(String code, String name) {
        return new LenientScheduleSummary(code, name, 0.0, 0.0, 0.0, "", 0, LenientScheduleSummaryStatus.PLANNED);
    }
}
