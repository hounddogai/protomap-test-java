package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackExposureMappingTaxRateRangeRule(double min, double max) implements FallbackExposureMappingRule {
    @Override
    public List<String> check(FallbackExposureMapping item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
