package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceSegmentNameLengthRule(int maxLength) implements StandalonePriceSegmentRule {
    @Override
    public List<String> check(StandalonePriceSegment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
