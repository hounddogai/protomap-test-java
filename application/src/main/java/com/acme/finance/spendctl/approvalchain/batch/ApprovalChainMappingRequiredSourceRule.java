package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainMappingRequiredSourceRule(String message) implements ApprovalChainMappingRule {
    @Override
    public List<String> check(ApprovalChainMapping item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
