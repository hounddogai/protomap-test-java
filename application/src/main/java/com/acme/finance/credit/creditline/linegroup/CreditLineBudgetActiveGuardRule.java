package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.List;

public record CreditLineBudgetActiveGuardRule(double limit) implements CreditLineBudgetRule {
    @Override
    public List<String> check(CreditLineBudget item) {
        if (item.isActive() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while active", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
