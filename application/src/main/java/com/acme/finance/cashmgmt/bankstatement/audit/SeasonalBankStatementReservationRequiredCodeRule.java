package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public record SeasonalBankStatementReservationRequiredCodeRule(
        String message) implements SeasonalBankStatementReservationRule {
    @Override
    public List<String> check(SeasonalBankStatementReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
