package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.List;

public record StrictLimitBreachEstimateTitleLengthRule(int maxLength) implements StrictLimitBreachEstimateRule {
    @Override
    public List<String> check(StrictLimitBreachEstimate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
