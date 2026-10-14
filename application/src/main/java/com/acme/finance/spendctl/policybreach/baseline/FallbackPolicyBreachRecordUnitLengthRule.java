package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record FallbackPolicyBreachRecordUnitLengthRule(int maxLength) implements FallbackPolicyBreachRecordRule {
    @Override
    public List<String> check(FallbackPolicyBreachRecord item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
