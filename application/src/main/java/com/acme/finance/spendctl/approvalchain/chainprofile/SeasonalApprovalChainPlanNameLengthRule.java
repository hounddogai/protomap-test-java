package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public record SeasonalApprovalChainPlanNameLengthRule(int maxLength) implements SeasonalApprovalChainPlanRule {
    @Override
    public List<String> check(SeasonalApprovalChainPlan item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
