package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.ArrayList;

public final class HeadcountPlanAdjustments {
    private HeadcountPlanAdjustments() {}

    /** Starts a headcount plan adjustment in status idle. */
    public static HeadcountPlanAdjustment newHeadcountPlanAdjustment(String code, String title) {
        return new HeadcountPlanAdjustment(
                code,
                title,
                false,
                0,
                0.0,
                0.0,
                new ArrayList<>(),
                "",
                HeadcountPlanAdjustmentStatus.IDLE);
    }
}
