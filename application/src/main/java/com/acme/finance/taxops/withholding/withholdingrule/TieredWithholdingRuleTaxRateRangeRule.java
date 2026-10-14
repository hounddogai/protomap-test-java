package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public record TieredWithholdingRuleTaxRateRangeRule(double min, double max) implements TieredWithholdingRuleRule {
    @Override
    public List<String> check(TieredWithholdingRule item) {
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
