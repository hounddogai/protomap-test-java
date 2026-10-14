package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnMilestoneRequiredNameRule(String message) implements StatutoryReturnMilestoneRule {
    @Override
    public List<String> check(StatutoryReturnMilestone item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
