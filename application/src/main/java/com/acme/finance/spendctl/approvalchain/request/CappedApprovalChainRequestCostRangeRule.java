package com.acme.finance.spendctl.approvalchain.request;

import java.util.ArrayList;
import java.util.List;

public record CappedApprovalChainRequestCostRangeRule(
        double min,
        double max) implements CappedApprovalChainRequestRule {
    @Override
    public List<String> check(CappedApprovalChainRequest item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
