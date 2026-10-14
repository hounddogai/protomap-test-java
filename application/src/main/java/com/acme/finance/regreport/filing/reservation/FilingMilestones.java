package com.acme.finance.regreport.filing.reservation;

public final class FilingMilestones {
    private FilingMilestones() {}

    /** Starts a filing milestone in status requested. */
    public static FilingMilestone newFilingMilestone(String code, String title) {
        return new FilingMilestone(code, title, 0.0, 0, "", 0.0, "", 0, FilingMilestoneStatus.REQUESTED);
    }
}
