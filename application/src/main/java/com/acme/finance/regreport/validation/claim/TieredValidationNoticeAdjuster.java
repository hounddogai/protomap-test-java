package com.acme.finance.regreport.validation.claim;

import java.util.List;

public record TieredValidationNoticeAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ValidationNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ValidationNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
