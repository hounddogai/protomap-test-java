package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.ArrayList;
import java.util.List;

public record TieredWithholdingReviewRequiredCodeRule(String message) implements TieredWithholdingReviewRule {
    @Override
    public List<String> check(TieredWithholdingReview item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
