package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.List;

public record PendingRatingProfileSourceLengthRule(int maxLength) implements PendingRatingProfileRule {
    @Override
    public List<String> check(PendingRatingProfile item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
