package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxReturnTemplateUpdatedAtRangeRule(int min, int max) implements PendingTaxReturnTemplateRule {
    @Override
    public List<String> check(PendingTaxReturnTemplate item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
