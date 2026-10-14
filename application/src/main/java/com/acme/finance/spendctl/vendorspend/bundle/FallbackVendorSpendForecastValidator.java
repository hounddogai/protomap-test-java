package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback vendor spend forecast. */
public record FallbackVendorSpendForecastValidator(List<FallbackVendorSpendForecastRule> rules) {
    public List<String> validate(FallbackVendorSpendForecast item) {
        List<String> problems = new ArrayList<>();
        for (FallbackVendorSpendForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackVendorSpendForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackVendorSpendForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackVendorSpendForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
