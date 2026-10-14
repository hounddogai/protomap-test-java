package com.acme.finance.revrec.standaloneprice.draft;

import java.util.ArrayList;
import java.util.List;

public record RollingStandalonePriceGroupCeilingRangeRule(
        double min,
        double max) implements RollingStandalonePriceGroupRule {
    @Override
    public List<String> check(RollingStandalonePriceGroup item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
