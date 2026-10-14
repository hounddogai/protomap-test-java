package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLeaseScheduleCounterpartyLengthRule(int maxLength) implements SeasonalLeaseScheduleRule {
    @Override
    public List<String> check(SeasonalLeaseSchedule item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
