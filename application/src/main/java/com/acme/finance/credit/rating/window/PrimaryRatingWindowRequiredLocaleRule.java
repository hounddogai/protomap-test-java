package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRatingWindowRequiredLocaleRule(String message) implements PrimaryRatingWindowRule {
    @Override
    public List<String> check(PrimaryRatingWindow item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
