package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingBankStatementReservationNameLengthRule(
        int maxLength) implements RollingBankStatementReservationRule {
    @Override
    public List<String> check(RollingBankStatementReservation item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
