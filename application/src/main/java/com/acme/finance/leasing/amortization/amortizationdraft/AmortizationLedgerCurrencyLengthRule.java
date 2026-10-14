package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public record AmortizationLedgerCurrencyLengthRule(int maxLength) implements AmortizationLedgerRule {
    @Override
    public List<String> check(AmortizationLedger item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
