package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public record WeightedNavThresholdTitleLengthRule(int maxLength) implements WeightedNavThresholdRule {
    @Override
    public List<String> check(WeightedNavThreshold item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
