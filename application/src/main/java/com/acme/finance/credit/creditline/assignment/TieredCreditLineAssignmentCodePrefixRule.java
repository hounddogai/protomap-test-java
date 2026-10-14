package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredCreditLineAssignmentCodePrefixRule(String prefix) implements TieredCreditLineAssignmentRule {
    @Override
    public List<String> check(TieredCreditLineAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
