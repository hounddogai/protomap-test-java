package com.acme.finance.credit.rating.group;

import java.util.ArrayList;
import java.util.List;

public record RatingSummaryRequiredNameRule(String message) implements RatingSummaryRule {
    @Override
    public List<String> check(RatingSummary item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
