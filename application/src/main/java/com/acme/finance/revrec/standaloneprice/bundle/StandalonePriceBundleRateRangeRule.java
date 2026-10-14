package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceBundleRateRangeRule(double min, double max) implements StandalonePriceBundleRule {
    @Override
    public List<String> check(StandalonePriceBundle item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
