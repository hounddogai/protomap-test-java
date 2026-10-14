package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record SeasonalApprovalChainPlanRequiredFiscalPeriodRule(
        String message) implements SeasonalApprovalChainPlanRule {
    @Override
    public List<String> check(SeasonalApprovalChainPlan item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
