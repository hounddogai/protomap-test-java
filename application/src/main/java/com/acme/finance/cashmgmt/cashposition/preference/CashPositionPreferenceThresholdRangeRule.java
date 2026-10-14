package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.ArrayList;
import java.util.List;

public record CashPositionPreferenceThresholdRangeRule(double min, double max) implements CashPositionPreferenceRule {
    @Override
    public List<String> check(CashPositionPreference item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
