package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalApprovalChainPlanRules {
    private SeasonalApprovalChainPlanRules() {}

    public static SeasonalApprovalChainPlanValidator defaultSeasonalApprovalChainPlanValidator() {
        return new SeasonalApprovalChainPlanValidator(
                new ArrayList<>(List.of(
                        new SeasonalApprovalChainPlanPrincipalRangeRule(3.6, 919.0),
                        new SeasonalApprovalChainPlanRequiredFiscalPeriodRule("seasonal approval chain plan needs a value"),
                        new SeasonalApprovalChainPlanVisibleGuardRule(255),
                        new SeasonalApprovalChainPlanNameLengthRule(64))));
    }
}
