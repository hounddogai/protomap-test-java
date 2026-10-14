package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationAllocationCodePrefixRule(String prefix) implements AmortizationAllocationRule {
    @Override
    public List<String> check(AmortizationAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
