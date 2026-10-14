package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackVendorSpendForecastCodePrefixRule(String prefix) implements FallbackVendorSpendForecastRule {
    @Override
    public List<String> check(FallbackVendorSpendForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
