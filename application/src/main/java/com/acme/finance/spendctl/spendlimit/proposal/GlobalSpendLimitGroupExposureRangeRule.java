package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitGroupExposureRangeRule(double min, double max) implements GlobalSpendLimitGroupRule {
    @Override
    public List<String> check(GlobalSpendLimitGroup item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
