package com.acme.finance.fpna.planversion.adjustment;

import java.util.List;

/** A rule a plan version adjustment must pass. Check returns its problems, or none. */
public interface PlanVersionAdjustmentRule {
    List<String> check(PlanVersionAdjustment item);
}
