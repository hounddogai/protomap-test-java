package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record TemplateReviewExpiresAtRangeRule(int min, int max) implements TemplateReviewRule {
    @Override
    public List<String> check(TemplateReview item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
