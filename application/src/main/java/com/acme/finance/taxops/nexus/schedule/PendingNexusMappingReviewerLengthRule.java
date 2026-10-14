package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;

public record PendingNexusMappingReviewerLengthRule(int maxLength) implements PendingNexusMappingRule {
    @Override
    public List<String> check(PendingNexusMapping item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
