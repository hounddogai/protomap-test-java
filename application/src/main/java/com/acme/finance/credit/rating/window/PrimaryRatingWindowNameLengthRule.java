package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRatingWindowNameLengthRule(int maxLength) implements PrimaryRatingWindowRule {
    @Override
    public List<String> check(PrimaryRatingWindow item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
