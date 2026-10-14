package com.acme.finance.investor.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record AllocationTemplateQuantityRangeRule(int min, int max) implements AllocationTemplateRule {
    @Override
    public List<String> check(AllocationTemplate item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
