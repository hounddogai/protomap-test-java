package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.List;

public record RatingEntryTitleLengthRule(int maxLength) implements RatingEntryRule {
    @Override
    public List<String> check(RatingEntry item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
