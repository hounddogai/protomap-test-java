package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.List;

public record RatingSegmentRequiredOwnerIdRule(String message) implements RatingSegmentRule {
    @Override
    public List<String> check(RatingSegment item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
