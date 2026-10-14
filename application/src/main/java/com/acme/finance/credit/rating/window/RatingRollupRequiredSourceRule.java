package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record RatingRollupRequiredSourceRule(String message) implements RatingRollupRule {
    @Override
    public List<String> check(RatingRollup item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
