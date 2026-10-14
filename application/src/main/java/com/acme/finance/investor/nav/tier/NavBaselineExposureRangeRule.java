package com.acme.finance.investor.nav.tier;

import java.util.ArrayList;
import java.util.List;

public record NavBaselineExposureRangeRule(double min, double max) implements NavBaselineRule {
    @Override
    public List<String> check(NavBaseline item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
