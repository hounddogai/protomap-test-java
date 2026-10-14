package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.List;

public record RatingSegmentOwnerIdLengthRule(int maxLength) implements RatingSegmentRule {
    @Override
    public List<String> check(RatingSegment item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
