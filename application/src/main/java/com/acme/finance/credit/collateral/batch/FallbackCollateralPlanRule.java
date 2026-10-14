package com.acme.finance.credit.collateral.batch;

import java.util.List;

/** A rule a fallback collateral plan must pass. Check returns its problems, or none. */
public interface FallbackCollateralPlanRule {
    List<String> check(FallbackCollateralPlan item);
}
