package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public record WithholdingReviewRequiredOwnerIdRule(String message) implements WithholdingReviewRule {
    @Override
    public List<String> check(WithholdingReview item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
