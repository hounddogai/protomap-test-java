package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.List;

public record PendingRatingProfileRequiredCodeRule(String message) implements PendingRatingProfileRule {
    @Override
    public List<String> check(PendingRatingProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
