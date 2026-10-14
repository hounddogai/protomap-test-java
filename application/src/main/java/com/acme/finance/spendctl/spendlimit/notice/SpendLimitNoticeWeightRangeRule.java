package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitNoticeWeightRangeRule(double min, double max) implements SpendLimitNoticeRule {
    @Override
    public List<String> check(SpendLimitNotice item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
