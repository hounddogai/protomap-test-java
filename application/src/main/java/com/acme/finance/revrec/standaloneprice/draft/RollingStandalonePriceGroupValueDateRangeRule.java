package com.acme.finance.revrec.standaloneprice.draft;

import java.util.ArrayList;
import java.util.List;

public record RollingStandalonePriceGroupValueDateRangeRule(
        int min,
        int max) implements RollingStandalonePriceGroupRule {
    @Override
    public List<String> check(RollingStandalonePriceGroup item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
