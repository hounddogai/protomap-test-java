package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;

public record RatingRuleRequiredSummaryRule(String message) implements RatingRuleRule {
    @Override
    public List<String> check(RatingRule item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
