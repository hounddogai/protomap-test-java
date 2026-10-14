package com.acme.finance.fpna.driver.window;

import java.util.ArrayList;
import java.util.List;

public record ManualDriverMetricCategoryLengthRule(int maxLength) implements ManualDriverMetricRule {
    @Override
    public List<String> check(ManualDriverMetric item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
