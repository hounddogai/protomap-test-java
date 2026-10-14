package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackTaxLotBudgetDescriptionLengthRule(int maxLength) implements FallbackTaxLotBudgetRule {
    @Override
    public List<String> check(FallbackTaxLotBudget item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
