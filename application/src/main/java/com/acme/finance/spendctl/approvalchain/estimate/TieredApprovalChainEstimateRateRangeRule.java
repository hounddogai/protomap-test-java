package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.ArrayList;
import java.util.List;

public record TieredApprovalChainEstimateRateRangeRule(
        double min,
        double max) implements TieredApprovalChainEstimateRule {
    @Override
    public List<String> check(TieredApprovalChainEstimate item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
