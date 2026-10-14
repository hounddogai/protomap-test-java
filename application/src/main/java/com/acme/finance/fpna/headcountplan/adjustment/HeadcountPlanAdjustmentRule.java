package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.List;

/** A rule a headcount plan adjustment must pass. Check returns its problems, or none. */
public interface HeadcountPlanAdjustmentRule {
    List<String> check(HeadcountPlanAdjustment item);
}
