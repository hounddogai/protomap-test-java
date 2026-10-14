package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public record WeightedPoolBaselineLocaleLengthRule(int maxLength) implements WeightedPoolBaselineRule {
    @Override
    public List<String> check(WeightedPoolBaseline item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
