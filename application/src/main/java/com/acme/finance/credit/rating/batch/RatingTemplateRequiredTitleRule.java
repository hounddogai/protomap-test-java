package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;

public record RatingTemplateRequiredTitleRule(String message) implements RatingTemplateRule {
    @Override
    public List<String> check(RatingTemplate item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
