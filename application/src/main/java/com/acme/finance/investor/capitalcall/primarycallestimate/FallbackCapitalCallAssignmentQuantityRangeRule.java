package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.ArrayList;
import java.util.List;

public record FallbackCapitalCallAssignmentQuantityRangeRule(
        int min,
        int max) implements FallbackCapitalCallAssignmentRule {
    @Override
    public List<String> check(FallbackCapitalCallAssignment item) {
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
