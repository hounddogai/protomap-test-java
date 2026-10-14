package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public record AmortizationDigestRequiredCurrencyRule(String message) implements AmortizationDigestRule {
    @Override
    public List<String> check(AmortizationDigest item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
