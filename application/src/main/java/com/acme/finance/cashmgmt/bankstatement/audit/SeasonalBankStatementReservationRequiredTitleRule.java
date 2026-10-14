package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public record SeasonalBankStatementReservationRequiredTitleRule(
        String message) implements SeasonalBankStatementReservationRule {
    @Override
    public List<String> check(SeasonalBankStatementReservation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
