package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDeferralMappingPrincipalRangeRule(double min, double max) implements AdaptiveDeferralMappingRule {
    @Override
    public List<String> check(AdaptiveDeferralMapping item) {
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
