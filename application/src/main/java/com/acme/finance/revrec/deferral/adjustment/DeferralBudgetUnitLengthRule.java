package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DeferralBudgetUnitLengthRule(int maxLength) implements DeferralBudgetRule {
    @Override
    public List<String> check(DeferralBudget item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
