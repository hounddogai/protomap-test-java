package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRatingOverrideGlAccountLengthRule(int maxLength) implements PrimaryRatingOverrideRule {
    @Override
    public List<String> check(PrimaryRatingOverride item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
