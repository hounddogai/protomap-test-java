package com.acme.finance.closeops.consolidation.plan;

public final class ConsolidationPlans {
    private ConsolidationPlans() {}

    /** Starts a consolidation plan in status proposed. */
    public static ConsolidationPlan newConsolidationPlan(String code, String title) {
        return new ConsolidationPlan(code, title, "", "", "", 0.0, "", 0, ConsolidationPlanStatus.PROPOSED);
    }
}
