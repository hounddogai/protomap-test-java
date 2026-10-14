package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public record DefaultNavPreferenceValueDateRangeRule(int min, int max) implements DefaultNavPreferenceRule {
    @Override
    public List<String> check(DefaultNavPreference item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
