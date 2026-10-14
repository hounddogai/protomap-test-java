package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record RatingRecordRequiredTitleRule(String message) implements RatingRecordRule {
    @Override
    public List<String> check(RatingRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
