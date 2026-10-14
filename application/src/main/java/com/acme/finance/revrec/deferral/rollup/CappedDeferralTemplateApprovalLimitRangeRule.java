package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralTemplateApprovalLimitRangeRule(
        double min,
        double max) implements CappedDeferralTemplateRule {
    @Override
    public List<String> check(CappedDeferralTemplate item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
