package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainMetricSummaryLengthRule(int maxLength) implements ApprovalChainMetricRule {
    @Override
    public List<String> check(ApprovalChainMetric item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
