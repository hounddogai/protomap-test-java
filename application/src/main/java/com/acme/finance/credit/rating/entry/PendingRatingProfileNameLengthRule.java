package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.List;

public record PendingRatingProfileNameLengthRule(int maxLength) implements PendingRatingProfileRule {
    @Override
    public List<String> check(PendingRatingProfile item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
