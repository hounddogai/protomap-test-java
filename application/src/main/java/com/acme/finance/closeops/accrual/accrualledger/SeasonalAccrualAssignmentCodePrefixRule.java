package com.acme.finance.closeops.accrual.accrualledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalAccrualAssignmentCodePrefixRule(String prefix) implements SeasonalAccrualAssignmentRule {
    @Override
    public List<String> check(SeasonalAccrualAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
