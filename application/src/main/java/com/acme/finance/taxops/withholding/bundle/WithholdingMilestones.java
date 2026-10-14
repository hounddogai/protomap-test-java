package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;

public final class WithholdingMilestones {
    private WithholdingMilestones() {}

    /** Starts a withholding milestone in status proposed. */
    public static WithholdingMilestone newWithholdingMilestone(String code, String title) {
        return new WithholdingMilestone(
                code,
                title,
                "",
                "",
                new ArrayList<>(),
                "",
                "",
                "",
                0.0,
                WithholdingMilestoneStatus.PROPOSED);
    }
}
