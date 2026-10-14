package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallMilestoneRequiredCodeRule(String message) implements CapitalCallMilestoneRule {
    @Override
    public List<String> check(CapitalCallMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
