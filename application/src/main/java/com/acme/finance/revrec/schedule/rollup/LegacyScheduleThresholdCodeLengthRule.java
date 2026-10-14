package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleThresholdCodeLengthRule(int maxLength) implements LegacyScheduleThresholdRule {
    @Override
    public List<String> check(LegacyScheduleThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
