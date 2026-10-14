package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualNoticeApprovalLimitRangeRule(double min, double max) implements LegacyAccrualNoticeRule {
    @Override
    public List<String> check(LegacyAccrualNotice item) {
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
