package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;

public record DefaultSpendLimitQuotaApprovalLimitRangeRule(
        double min,
        double max) implements DefaultSpendLimitQuotaRule {
    @Override
    public List<String> check(DefaultSpendLimitQuota item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
