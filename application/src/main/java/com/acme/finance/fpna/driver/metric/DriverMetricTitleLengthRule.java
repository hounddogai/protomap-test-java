package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public record DriverMetricTitleLengthRule(int maxLength) implements DriverMetricRule {
    @Override
    public List<String> check(DriverMetric item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
