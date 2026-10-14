package com.acme.finance.fpna.headcountplan.tier;

public final class HeadcountPlanSummaries {
    private HeadcountPlanSummaries() {}

    /** Starts a headcount plan summary in status new. */
    public static HeadcountPlanSummary newHeadcountPlanSummary(String code, String title) {
        return new HeadcountPlanSummary(code, title, "", 0, 0, 0, HeadcountPlanSummaryStatus.NEW);
    }
}
