package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.List;

public record TieredProvisionProfileFxRateRangeRule(double min, double max) implements TieredProvisionProfileRule {
    @Override
    public List<String> check(TieredProvisionProfile item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
