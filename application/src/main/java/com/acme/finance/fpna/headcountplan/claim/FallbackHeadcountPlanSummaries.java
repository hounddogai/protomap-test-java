package com.acme.finance.fpna.headcountplan.claim;

public final class FallbackHeadcountPlanSummaries {
    private FallbackHeadcountPlanSummaries() {}

    /** Starts a fallback headcount plan summary in status new. */
    public static FallbackHeadcountPlanSummary newFallbackHeadcountPlanSummary(String code, String label) {
        return new FallbackHeadcountPlanSummary(
                code,
                label,
                false,
                "",
                false,
                "",
                0,
                0.0,
                0.0,
                0,
                0,
                FallbackHeadcountPlanSummaryStatus.NEW);
    }
}
