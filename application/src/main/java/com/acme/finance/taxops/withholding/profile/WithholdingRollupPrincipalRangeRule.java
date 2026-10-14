package com.acme.finance.taxops.withholding.profile;

import java.util.ArrayList;
import java.util.List;

public record WithholdingRollupPrincipalRangeRule(double min, double max) implements WithholdingRollupRule {
    @Override
    public List<String> check(WithholdingRollup item) {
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
