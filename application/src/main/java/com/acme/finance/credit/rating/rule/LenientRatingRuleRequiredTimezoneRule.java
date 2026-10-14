package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public record LenientRatingRuleRequiredTimezoneRule(String message) implements LenientRatingRuleRule {
    @Override
    public List<String> check(LenientRatingRule item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
