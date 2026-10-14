package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.ArrayList;
import java.util.List;

public record WithholdingBudgetArchivedGuardRule(double limit) implements WithholdingBudgetRule {
    @Override
    public List<String> check(WithholdingBudget item) {
        if (item.isArchived() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while archived", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
