package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record TieredAmortizationAuditActiveGuardRule(double limit) implements TieredAmortizationAuditRule {
    @Override
    public List<String> check(TieredAmortizationAudit item) {
        if (item.isActive() && item.getInterestRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("interest rate %s exceeds %s while active", item.getInterestRate(), limit)));
        }
        return new ArrayList<>();
    }
}
