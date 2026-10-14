package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualAmortizationProfileCodePrefixRule(String prefix) implements ManualAmortizationProfileRule {
    @Override
    public List<String> check(ManualAmortizationProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
