package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;

public record FallbackNexusScheduleInvoiceRefLengthRule(int maxLength) implements FallbackNexusScheduleRule {
    @Override
    public List<String> check(FallbackNexusSchedule item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
