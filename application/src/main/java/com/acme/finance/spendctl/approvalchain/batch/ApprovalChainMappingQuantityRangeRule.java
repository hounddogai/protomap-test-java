package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainMappingQuantityRangeRule(int min, int max) implements ApprovalChainMappingRule {
    @Override
    public List<String> check(ApprovalChainMapping item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
