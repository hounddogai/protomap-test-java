package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record RatingTargetRequiredLabelRule(String message) implements RatingTargetRule {
    @Override
    public List<String> check(RatingTarget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
