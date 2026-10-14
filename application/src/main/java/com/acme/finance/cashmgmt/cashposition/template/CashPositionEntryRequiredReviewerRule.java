package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;

public record CashPositionEntryRequiredReviewerRule(String message) implements CashPositionEntryRule {
    @Override
    public List<String> check(CashPositionEntry item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
