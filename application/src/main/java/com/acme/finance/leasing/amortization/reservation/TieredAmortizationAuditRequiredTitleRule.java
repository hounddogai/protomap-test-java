package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record TieredAmortizationAuditRequiredTitleRule(String message) implements TieredAmortizationAuditRule {
    @Override
    public List<String> check(TieredAmortizationAudit item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
