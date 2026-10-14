package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRatingOverrideNameLengthRule(int maxLength) implements PrimaryRatingOverrideRule {
    @Override
    public List<String> check(PrimaryRatingOverride item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
