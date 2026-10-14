package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainCycleRequiredUnitRule(String message) implements ApprovalChainCycleRule {
    @Override
    public List<String> check(ApprovalChainCycle item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
