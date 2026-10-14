package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public record LenientRatingRuleTimezoneLengthRule(int maxLength) implements LenientRatingRuleRule {
    @Override
    public List<String> check(LenientRatingRule item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
