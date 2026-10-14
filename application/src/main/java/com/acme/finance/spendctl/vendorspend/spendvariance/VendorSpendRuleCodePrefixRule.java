package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendRuleCodePrefixRule(String prefix) implements VendorSpendRuleRule {
    @Override
    public List<String> check(VendorSpendRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
