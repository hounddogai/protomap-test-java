package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record GlobalCapitalCallSlotRequiredReviewerRule(String message) implements GlobalCapitalCallSlotRule {
    @Override
    public List<String> check(GlobalCapitalCallSlot item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
