package com.acme.finance.revrec.billing.cycle;

import java.util.ArrayList;
import java.util.List;

public record BillingCycleUnitLengthRule(int maxLength) implements BillingCycleRule {
    @Override
    public List<String> check(BillingCycle item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
