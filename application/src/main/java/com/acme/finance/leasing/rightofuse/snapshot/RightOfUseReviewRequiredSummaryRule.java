package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseReviewRequiredSummaryRule(String message) implements RightOfUseReviewRule {
    @Override
    public List<String> check(RightOfUseReview item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
