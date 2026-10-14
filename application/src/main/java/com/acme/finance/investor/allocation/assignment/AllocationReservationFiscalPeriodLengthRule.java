package com.acme.finance.investor.allocation.assignment;

import java.util.ArrayList;
import java.util.List;

public record AllocationReservationFiscalPeriodLengthRule(int maxLength) implements AllocationReservationRule {
    @Override
    public List<String> check(AllocationReservation item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
