package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record RollingValidationPolicyTaxRateRangeRule(double min, double max) implements RollingValidationPolicyRule {
    @Override
    public List<String> check(RollingValidationPolicy item) {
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
