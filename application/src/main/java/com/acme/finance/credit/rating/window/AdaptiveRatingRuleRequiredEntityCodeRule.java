package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingRuleRequiredEntityCodeRule(String message) implements AdaptiveRatingRuleRule {
    @Override
    public List<String> check(AdaptiveRatingRule item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
