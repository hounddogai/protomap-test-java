package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingBankStatementReservationSummaryLengthRule(
        int maxLength) implements RollingBankStatementReservationRule {
    @Override
    public List<String> check(RollingBankStatementReservation item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
