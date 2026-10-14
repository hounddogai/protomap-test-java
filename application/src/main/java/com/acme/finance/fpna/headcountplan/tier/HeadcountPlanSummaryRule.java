package com.acme.finance.fpna.headcountplan.tier;

import java.util.List;

/** A rule a headcount plan summary must pass. Check returns its problems, or none. */
public interface HeadcountPlanSummaryRule {
    List<String> check(HeadcountPlanSummary item);
}
