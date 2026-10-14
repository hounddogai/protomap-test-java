package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveNavReviewRequiredLabelRule(String message) implements AdaptiveNavReviewRule {
    @Override
    public List<String> check(AdaptiveNavReview item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
