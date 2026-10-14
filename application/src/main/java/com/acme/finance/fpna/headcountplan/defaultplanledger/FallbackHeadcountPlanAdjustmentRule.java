package com.acme.finance.fpna.headcountplan.defaultplanledger;

import java.util.List;

/** A rule a fallback headcount plan adjustment must pass. Check returns its problems, or none. */
public interface FallbackHeadcountPlanAdjustmentRule {
    List<String> check(FallbackHeadcountPlanAdjustment item);
}
