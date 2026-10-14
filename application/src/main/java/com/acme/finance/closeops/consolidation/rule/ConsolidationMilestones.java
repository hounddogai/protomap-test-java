package com.acme.finance.closeops.consolidation.rule;

public final class ConsolidationMilestones {
    private ConsolidationMilestones() {}

    /** Starts a consolidation milestone in status idle. */
    public static ConsolidationMilestone newConsolidationMilestone(String code, String label) {
        return new ConsolidationMilestone(code, label, 0.0, 0.0, 0, "", 0, ConsolidationMilestoneStatus.IDLE);
    }
}
