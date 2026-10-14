package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record RegionalExposureManifestDiscountRangeRule(
        double min,
        double max) implements RegionalExposureManifestRule {
    @Override
    public List<String> check(RegionalExposureManifest item) {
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
