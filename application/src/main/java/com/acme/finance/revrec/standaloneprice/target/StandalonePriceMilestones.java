package com.acme.finance.revrec.standaloneprice.target;

public final class StandalonePriceMilestones {
    private StandalonePriceMilestones() {}

    /** Starts a standalone price milestone in status created. */
    public static StandalonePriceMilestone newStandalonePriceMilestone(String code, String title) {
        return new StandalonePriceMilestone(
                code,
                title,
                0,
                0.0,
                0.0,
                0,
                0,
                0,
                0,
                StandalonePriceMilestoneStatus.CREATED);
    }
}
