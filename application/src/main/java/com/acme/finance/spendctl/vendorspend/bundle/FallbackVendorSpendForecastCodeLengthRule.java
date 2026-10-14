package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackVendorSpendForecastCodeLengthRule(int maxLength) implements FallbackVendorSpendForecastRule {
    @Override
    public List<String> check(FallbackVendorSpendForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
