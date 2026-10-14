package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public record CappedApprovalChainCheckpointTaxRateRangeRule(
        double min,
        double max) implements CappedApprovalChainCheckpointRule {
    @Override
    public List<String> check(CappedApprovalChainCheckpoint item) {
        double value = item.getTaxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tax rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tax rate %s is above %s", value, max));
        }
        return problems;
    }
}
