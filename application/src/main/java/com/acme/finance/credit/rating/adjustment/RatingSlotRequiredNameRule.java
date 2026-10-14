package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RatingSlotRequiredNameRule(String message) implements RatingSlotRule {
    @Override
    public List<String> check(RatingSlot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
