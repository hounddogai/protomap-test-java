package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record FilingBaselineExposureRangeRule(double min, double max) implements FilingBaselineRule {
    @Override
    public List<String> check(FilingBaseline item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
