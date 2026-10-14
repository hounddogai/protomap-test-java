package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnReviewRequiredLabelRule(String message) implements LegacyTaxReturnReviewRule {
    @Override
    public List<String> check(LegacyTaxReturnReview item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
