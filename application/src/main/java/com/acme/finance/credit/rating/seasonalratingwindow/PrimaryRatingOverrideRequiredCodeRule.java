package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRatingOverrideRequiredCodeRule(String message) implements PrimaryRatingOverrideRule {
    @Override
    public List<String> check(PrimaryRatingOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
