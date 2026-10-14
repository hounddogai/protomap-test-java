package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNexusRequestReviewerLengthRule(int maxLength) implements SeasonalNexusRequestRule {
    @Override
    public List<String> check(SeasonalNexusRequest item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
