package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationPlanDescriptionLengthRule(int maxLength) implements CappedEliminationPlanRule {
    @Override
    public List<String> check(CappedEliminationPlan item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
