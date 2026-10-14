package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record WithholdingTemplateAmountRangeRule(double min, double max) implements WithholdingTemplateRule {
    @Override
    public List<String> check(WithholdingTemplate item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
