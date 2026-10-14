package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRatingSummaryCounterpartyLengthRule(int maxLength) implements ScheduledRatingSummaryRule {
    @Override
    public List<String> check(ScheduledRatingSummary item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
