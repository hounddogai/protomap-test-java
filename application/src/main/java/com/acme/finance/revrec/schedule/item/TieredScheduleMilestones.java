package com.acme.finance.revrec.schedule.item;

import java.util.ArrayList;

public final class TieredScheduleMilestones {
    private TieredScheduleMilestones() {}

    /** Starts a tiered schedule milestone in status idle. */
    public static TieredScheduleMilestone newTieredScheduleMilestone(String code, String label) {
        return new TieredScheduleMilestone(
                code,
                label,
                "",
                0.0,
                "",
                0,
                0,
                "",
                new ArrayList<>(),
                "",
                0.0,
                TieredScheduleMilestoneStatus.IDLE);
    }
}
