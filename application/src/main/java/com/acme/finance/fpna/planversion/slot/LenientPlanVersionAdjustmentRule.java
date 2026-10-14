package com.acme.finance.fpna.planversion.slot;

import java.util.List;

/** A rule a lenient plan version adjustment must pass. Check returns its problems, or none. */
public interface LenientPlanVersionAdjustmentRule {
    List<String> check(LenientPlanVersionAdjustment item);
}
