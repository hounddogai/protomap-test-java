package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public record RatingMappingRequiredSegmentRule(String message) implements RatingMappingRule {
    @Override
    public List<String> check(RatingMapping item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
