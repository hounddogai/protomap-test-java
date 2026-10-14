package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalApprovalChainTargetRequiredNameRule(String message) implements SeasonalApprovalChainTargetRule {
    @Override
    public List<String> check(SeasonalApprovalChainTarget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
