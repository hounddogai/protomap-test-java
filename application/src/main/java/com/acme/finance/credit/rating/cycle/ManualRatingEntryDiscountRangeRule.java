package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record ManualRatingEntryDiscountRangeRule(double min, double max) implements ManualRatingEntryRule {
    @Override
    public List<String> check(ManualRatingEntry item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
