package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;

public record LenientStandalonePriceSlotDiscountRangeRule(
        double min,
        double max) implements LenientStandalonePriceSlotRule {
    @Override
    public List<String> check(LenientStandalonePriceSlot item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
