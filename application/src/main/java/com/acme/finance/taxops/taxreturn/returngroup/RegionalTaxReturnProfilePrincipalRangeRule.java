package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxReturnProfilePrincipalRangeRule(
        double min,
        double max) implements RegionalTaxReturnProfileRule {
    @Override
    public List<String> check(RegionalTaxReturnProfile item) {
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
