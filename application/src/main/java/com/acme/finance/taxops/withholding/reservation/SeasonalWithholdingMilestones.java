package com.acme.finance.taxops.withholding.reservation;

public final class SeasonalWithholdingMilestones {
    private SeasonalWithholdingMilestones() {}

    /** Starts a seasonal withholding milestone in status idle. */
    public static SeasonalWithholdingMilestone newSeasonalWithholdingMilestone(String code, String title) {
        return new SeasonalWithholdingMilestone(
                code,
                title,
                false,
                0,
                "",
                0,
                0,
                SeasonalWithholdingMilestoneStatus.IDLE);
    }
}
