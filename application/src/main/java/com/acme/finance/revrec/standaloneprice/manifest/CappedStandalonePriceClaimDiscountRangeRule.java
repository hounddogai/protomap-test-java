package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.ArrayList;
import java.util.List;

public record CappedStandalonePriceClaimDiscountRangeRule(
        double min,
        double max) implements CappedStandalonePriceClaimRule {
    @Override
    public List<String> check(CappedStandalonePriceClaim item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
