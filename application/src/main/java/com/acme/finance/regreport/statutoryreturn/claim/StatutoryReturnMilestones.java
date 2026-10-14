package com.acme.finance.regreport.statutoryreturn.claim;

public final class StatutoryReturnMilestones {
    private StatutoryReturnMilestones() {}

    /** Starts a statutory return milestone in status planned. */
    public static StatutoryReturnMilestone newStatutoryReturnMilestone(String code, String name) {
        return new StatutoryReturnMilestone(
                code,
                name,
                0.0,
                0,
                false,
                "",
                0,
                0.0,
                StatutoryReturnMilestoneStatus.PLANNED);
    }
}
