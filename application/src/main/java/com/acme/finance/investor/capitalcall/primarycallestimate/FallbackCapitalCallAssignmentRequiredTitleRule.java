package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.ArrayList;
import java.util.List;

public record FallbackCapitalCallAssignmentRequiredTitleRule(
        String message) implements FallbackCapitalCallAssignmentRule {
    @Override
    public List<String> check(FallbackCapitalCallAssignment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
