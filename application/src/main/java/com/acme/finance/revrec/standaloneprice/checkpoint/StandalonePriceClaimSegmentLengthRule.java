package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceClaimSegmentLengthRule(int maxLength) implements StandalonePriceClaimRule {
    @Override
    public List<String> check(StandalonePriceClaim item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
