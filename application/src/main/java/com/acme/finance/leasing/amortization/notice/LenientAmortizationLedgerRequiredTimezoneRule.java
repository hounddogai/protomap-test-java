package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;

public record LenientAmortizationLedgerRequiredTimezoneRule(String message) implements LenientAmortizationLedgerRule {
    @Override
    public List<String> check(LenientAmortizationLedger item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
