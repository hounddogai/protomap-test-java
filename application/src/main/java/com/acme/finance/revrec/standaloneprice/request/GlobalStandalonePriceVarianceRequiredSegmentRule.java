package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.List;

public record GlobalStandalonePriceVarianceRequiredSegmentRule(
        String message) implements GlobalStandalonePriceVarianceRule {
    @Override
    public List<String> check(GlobalStandalonePriceVariance item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
