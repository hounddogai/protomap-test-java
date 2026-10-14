package com.acme.finance.fpna.headcountplan.claim;

import java.util.List;

/** A rule a fallback headcount plan summary must pass. Check returns its problems, or none. */
public interface FallbackHeadcountPlanSummaryRule {
    List<String> check(FallbackHeadcountPlanSummary item);
}
