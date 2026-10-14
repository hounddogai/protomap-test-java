package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public record ManualVendorSpendVarianceDurationMinutesRangeRule(
        int min,
        int max) implements ManualVendorSpendVarianceRule {
    @Override
    public List<String> check(ManualVendorSpendVariance item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
