package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainMetricRequiredPhoneRule(String message) implements ApprovalChainMetricRule {
    @Override
    public List<String> check(ApprovalChainMetric item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
