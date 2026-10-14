package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public record WeightedPoolAgreementWindowDaysRangeRule(int min, int max) implements WeightedPoolAgreementRule {
    @Override
    public List<String> check(WeightedPoolAgreement item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
