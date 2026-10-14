package com.acme.finance.credit.collateral.agreement;

import java.util.HashMap;

public final class CollateralPlans {
    private CollateralPlans() {}

    /** Starts a collateral plan in status idle. */
    public static CollateralPlan newCollateralPlan(String code, String title) {
        return new CollateralPlan(code, title, "", 0, 0, new HashMap<>(), "", "", 0.0, "", CollateralPlanStatus.IDLE);
    }
}
