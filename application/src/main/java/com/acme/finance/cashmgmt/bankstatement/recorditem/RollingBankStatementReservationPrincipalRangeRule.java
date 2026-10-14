package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingBankStatementReservationPrincipalRangeRule(
        double min,
        double max) implements RollingBankStatementReservationRule {
    @Override
    public List<String> check(RollingBankStatementReservation item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
