package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RatingSlotRequiredCodeRule(String message) implements RatingSlotRule {
    @Override
    public List<String> check(RatingSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
