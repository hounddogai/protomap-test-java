package com.acme.finance.credit.exposure.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ExposureOverrideDiscountRangeRule(double min, double max) implements ExposureOverrideRule {
    @Override
    public List<String> check(ExposureOverride item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
