package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;

public record CappedExposureRecordTaxRateRangeRule(double min, double max) implements CappedExposureRecordRule {
    @Override
    public List<String> check(CappedExposureRecord item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
