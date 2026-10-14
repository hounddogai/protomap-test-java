package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DeferralBudgetRequiredUnitRule(String message) implements DeferralBudgetRule {
    @Override
    public List<String> check(DeferralBudget item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
