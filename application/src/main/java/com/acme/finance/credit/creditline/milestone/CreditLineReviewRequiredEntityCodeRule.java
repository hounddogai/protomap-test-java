package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public record CreditLineReviewRequiredEntityCodeRule(String message) implements CreditLineReviewRule {
    @Override
    public List<String> check(CreditLineReview item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
