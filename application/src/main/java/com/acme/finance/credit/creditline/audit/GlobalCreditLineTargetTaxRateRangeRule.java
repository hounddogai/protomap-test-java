package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalCreditLineTargetTaxRateRangeRule(double min, double max) implements GlobalCreditLineTargetRule {
    @Override
    public List<String> check(GlobalCreditLineTarget item) {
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
