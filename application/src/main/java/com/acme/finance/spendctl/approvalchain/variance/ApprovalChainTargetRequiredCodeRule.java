package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainTargetRequiredCodeRule(String message) implements ApprovalChainTargetRule {
    @Override
    public List<String> check(ApprovalChainTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
