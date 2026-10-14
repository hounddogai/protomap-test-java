package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public record AmortizationLedgerRequiredCurrencyRule(String message) implements AmortizationLedgerRule {
    @Override
    public List<String> check(AmortizationLedger item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
