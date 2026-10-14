package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainTemplateRatioRangeRule(double min, double max) implements ApprovalChainTemplateRule {
    @Override
    public List<String> check(ApprovalChainTemplate item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
