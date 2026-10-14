package com.acme.finance.fpna.headcountplan.draft;

public final class LenientHeadcountPlanSummaries {
    private LenientHeadcountPlanSummaries() {}

    /** Starts a lenient headcount plan summary in status created. */
    public static LenientHeadcountPlanSummary newLenientHeadcountPlanSummary(String code, String name) {
        return new LenientHeadcountPlanSummary(code, name, 0.0, "", 0, LenientHeadcountPlanSummaryStatus.CREATED);
    }
}
