package com.acme.finance.spendctl.approvalchain.cycle;

public final class SeasonalApprovalChainTargets {
    private SeasonalApprovalChainTargets() {}

    /** Starts a seasonal approval chain target in status created. */
    public static SeasonalApprovalChainTarget newSeasonalApprovalChainTarget(String code, String name) {
        return new SeasonalApprovalChainTarget(
                code,
                name,
                0,
                "",
                0.0,
                "",
                "",
                SeasonalApprovalChainTargetStatus.CREATED);
    }
}
