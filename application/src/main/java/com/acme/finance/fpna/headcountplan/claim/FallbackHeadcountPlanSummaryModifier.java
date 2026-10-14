package com.acme.finance.fpna.headcountplan.claim;

/** One step of the fallback headcount plan summary calculation. */
public interface FallbackHeadcountPlanSummaryModifier {
    String describe();

    double adjust(FallbackHeadcountPlanSummary item, double value);
}
