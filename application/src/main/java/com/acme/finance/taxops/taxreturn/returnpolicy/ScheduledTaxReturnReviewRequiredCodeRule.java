package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnReviewRequiredCodeRule(String message) implements ScheduledTaxReturnReviewRule {
    @Override
    public List<String> check(ScheduledTaxReturnReview item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
