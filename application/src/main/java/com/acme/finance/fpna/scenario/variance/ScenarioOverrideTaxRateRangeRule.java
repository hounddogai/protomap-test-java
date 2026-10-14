package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record ScenarioOverrideTaxRateRangeRule(double min, double max) implements ScenarioOverrideRule {
    @Override
    public List<String> check(ScenarioOverride item) {
        double value = item.getTaxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tax rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tax rate %s is above %s", value, max));
        }
        return problems;
    }
}
