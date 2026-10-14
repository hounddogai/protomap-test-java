package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingSlotCodePrefixRule(String prefix) implements RatingSlotRule {
    @Override
    public List<String> check(RatingSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
