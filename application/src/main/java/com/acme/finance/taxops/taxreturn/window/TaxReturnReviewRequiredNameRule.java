package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnReviewRequiredNameRule(String message) implements TaxReturnReviewRule {
    @Override
    public List<String> check(TaxReturnReview item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
