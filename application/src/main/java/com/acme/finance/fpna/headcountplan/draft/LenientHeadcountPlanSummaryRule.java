package com.acme.finance.fpna.headcountplan.draft;

import java.util.List;

/** A rule a lenient headcount plan summary must pass. Check returns its problems, or none. */
public interface LenientHeadcountPlanSummaryRule {
    List<String> check(LenientHeadcountPlanSummary item);
}
