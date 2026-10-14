package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record RatingTargetRequiredGlAccountRule(String message) implements RatingTargetRule {
    @Override
    public List<String> check(RatingTarget item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
