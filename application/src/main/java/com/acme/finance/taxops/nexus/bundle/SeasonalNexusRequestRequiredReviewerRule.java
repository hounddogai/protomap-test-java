package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNexusRequestRequiredReviewerRule(String message) implements SeasonalNexusRequestRule {
    @Override
    public List<String> check(SeasonalNexusRequest item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
