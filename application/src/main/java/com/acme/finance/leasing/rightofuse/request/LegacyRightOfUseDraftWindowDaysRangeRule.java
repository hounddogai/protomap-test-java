package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUseDraftWindowDaysRangeRule(int min, int max) implements LegacyRightOfUseDraftRule {
    @Override
    public List<String> check(LegacyRightOfUseDraft item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
