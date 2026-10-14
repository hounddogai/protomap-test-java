package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;

public record FallbackNexusScheduleRequiredInvoiceRefRule(String message) implements FallbackNexusScheduleRule {
    @Override
    public List<String> check(FallbackNexusSchedule item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
