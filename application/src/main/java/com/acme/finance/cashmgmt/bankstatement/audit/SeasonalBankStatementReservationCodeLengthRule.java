package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public record SeasonalBankStatementReservationCodeLengthRule(
        int maxLength) implements SeasonalBankStatementReservationRule {
    @Override
    public List<String> check(SeasonalBankStatementReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
