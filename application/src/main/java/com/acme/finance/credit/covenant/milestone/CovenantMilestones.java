package com.acme.finance.credit.covenant.milestone;

public final class CovenantMilestones {
    private CovenantMilestones() {}

    /** Starts a covenant milestone in status draft. */
    public static CovenantMilestone newCovenantMilestone(String code, String label) {
        return new CovenantMilestone(code, label, 0, "", "", 0, false, 0, "", CovenantMilestoneStatus.DRAFT);
    }
}
