package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachReservationCounterpartyLengthRule(int maxLength) implements PolicyBreachReservationRule {
    @Override
    public List<String> check(PolicyBreachReservation item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
