package com.acme.finance.investor.allocation.assignment;

import java.util.ArrayList;
import java.util.List;

public record AllocationReservationCodeLengthRule(int maxLength) implements AllocationReservationRule {
    @Override
    public List<String> check(AllocationReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
