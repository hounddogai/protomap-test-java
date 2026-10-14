package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record GlobalTaxReturnLedgerRequiredFiscalPeriodRule(String message) implements GlobalTaxReturnLedgerRule {
    @Override
    public List<String> check(GlobalTaxReturnLedger item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
