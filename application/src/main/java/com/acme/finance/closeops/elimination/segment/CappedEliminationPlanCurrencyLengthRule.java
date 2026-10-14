package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationPlanCurrencyLengthRule(int maxLength) implements CappedEliminationPlanRule {
    @Override
    public List<String> check(CappedEliminationPlan item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
