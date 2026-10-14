package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public record ExposureManifestBudgetRangeRule(double min, double max) implements ExposureManifestRule {
    @Override
    public List<String> check(ExposureManifest item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
