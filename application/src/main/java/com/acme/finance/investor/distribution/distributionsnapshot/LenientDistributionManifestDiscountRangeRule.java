package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LenientDistributionManifestDiscountRangeRule(
        double min,
        double max) implements LenientDistributionManifestRule {
    @Override
    public List<String> check(LenientDistributionManifest item) {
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
