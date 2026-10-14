package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public record RatingRequestRequiredLabelRule(String message) implements RatingRequestRule {
    @Override
    public List<String> check(RatingRequest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
