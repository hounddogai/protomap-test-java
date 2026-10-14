package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverLedgerRequiredFiscalPeriodRule(String message) implements GlobalDriverLedgerRule {
    @Override
    public List<String> check(GlobalDriverLedger item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
