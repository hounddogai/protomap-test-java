package com.acme.finance.revrec.standaloneprice.score;

public final class ManualStandalonePriceMilestones {
    private ManualStandalonePriceMilestones() {}

    /** Starts a manual standalone price milestone in status planned. */
    public static ManualStandalonePriceMilestone newManualStandalonePriceMilestone(String code, String title) {
        return new ManualStandalonePriceMilestone(
                code,
                title,
                0,
                0,
                "",
                "",
                0,
                0,
                ManualStandalonePriceMilestoneStatus.PLANNED);
    }
}
