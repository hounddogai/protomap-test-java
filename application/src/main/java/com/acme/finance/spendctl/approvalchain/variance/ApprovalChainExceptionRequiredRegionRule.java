package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainExceptionRequiredRegionRule(String message) implements ApprovalChainExceptionRule {
    @Override
    public List<String> check(ApprovalChainException item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
