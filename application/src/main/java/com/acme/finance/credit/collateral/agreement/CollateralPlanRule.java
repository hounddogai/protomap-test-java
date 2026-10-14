package com.acme.finance.credit.collateral.agreement;

import java.util.List;

/** A rule a collateral plan must pass. Check returns its problems, or none. */
public interface CollateralPlanRule {
    List<String> check(CollateralPlan item);
}
