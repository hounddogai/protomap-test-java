package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public record LegacyValidationDigestMarginRangeRule(double min, double max) implements LegacyValidationDigestRule {
    @Override
    public List<String> check(LegacyValidationDigest item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
