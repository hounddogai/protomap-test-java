package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationLedgerSourceLengthRule(
        int maxLength) implements GlobalPerformanceObligationLedgerRule {
    @Override
    public List<String> check(GlobalPerformanceObligationLedger item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
