package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationPlanNameLengthRule(int maxLength) implements CappedEliminationPlanRule {
    @Override
    public List<String> check(CappedEliminationPlan item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
