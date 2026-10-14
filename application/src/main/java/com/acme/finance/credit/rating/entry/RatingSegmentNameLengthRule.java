package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.List;

public record RatingSegmentNameLengthRule(int maxLength) implements RatingSegmentRule {
    @Override
    public List<String> check(RatingSegment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
