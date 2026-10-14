package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackTaxLotBudgetCodePrefixRule(String prefix) implements FallbackTaxLotBudgetRule {
    @Override
    public List<String> check(FallbackTaxLotBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
