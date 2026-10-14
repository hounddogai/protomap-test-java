package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackVendorSpendForecastVersionRangeRule(int min, int max) implements FallbackVendorSpendForecastRule {
    @Override
    public List<String> check(FallbackVendorSpendForecast item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
