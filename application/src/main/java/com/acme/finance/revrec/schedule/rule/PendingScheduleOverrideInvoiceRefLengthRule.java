package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record PendingScheduleOverrideInvoiceRefLengthRule(int maxLength) implements PendingScheduleOverrideRule {
    @Override
    public List<String> check(PendingScheduleOverride item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
