package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalSweepThresholdCodeLengthRule(int maxLength) implements SeasonalSweepThresholdRule {
    @Override
    public List<String> check(SeasonalSweepThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
