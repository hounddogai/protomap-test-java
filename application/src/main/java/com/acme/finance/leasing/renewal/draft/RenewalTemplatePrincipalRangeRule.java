package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public record RenewalTemplatePrincipalRangeRule(double min, double max) implements RenewalTemplateRule {
    @Override
    public List<String> check(RenewalTemplate item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
