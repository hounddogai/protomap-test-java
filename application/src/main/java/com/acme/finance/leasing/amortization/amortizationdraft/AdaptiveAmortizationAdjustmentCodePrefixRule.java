package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveAmortizationAdjustmentCodePrefixRule(
        String prefix) implements AdaptiveAmortizationAdjustmentRule {
    @Override
    public List<String> check(AdaptiveAmortizationAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
