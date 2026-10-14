package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.HashMap;

public final class HeadcountPlanVariances {
    private HeadcountPlanVariances() {}

    /** Starts a headcount plan variance in status draft. */
    public static HeadcountPlanVariance newHeadcountPlanVariance(String code, String label) {
        return new HeadcountPlanVariance(code, label, "", 0.0, 0, new HashMap<>(), HeadcountPlanVarianceStatus.DRAFT);
    }
}
