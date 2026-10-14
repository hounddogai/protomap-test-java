package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingRuleLabelLengthRule(int maxLength) implements AdaptiveRatingRuleRule {
    @Override
    public List<String> check(AdaptiveRatingRule item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
