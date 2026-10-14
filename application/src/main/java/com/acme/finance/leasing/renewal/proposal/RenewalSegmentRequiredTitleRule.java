package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.List;

public record RenewalSegmentRequiredTitleRule(String message) implements RenewalSegmentRule {
    @Override
    public List<String> check(RenewalSegment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
