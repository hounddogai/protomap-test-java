package com.acme.finance.leasing.remeasurement.metric;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementMappingValueDateRangeRule(int min, int max) implements RemeasurementMappingRule {
    @Override
    public List<String> check(RemeasurementMapping item) {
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
