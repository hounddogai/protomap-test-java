package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public record ManualVendorSpendVarianceRatioRangeRule(double min, double max) implements ManualVendorSpendVarianceRule {
    @Override
    public List<String> check(ManualVendorSpendVariance item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
