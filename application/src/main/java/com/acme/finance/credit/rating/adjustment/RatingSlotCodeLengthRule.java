package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RatingSlotCodeLengthRule(int maxLength) implements RatingSlotRule {
    @Override
    public List<String> check(RatingSlot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
