package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceScheduleRequiredInvoiceRefRule(String message) implements StandalonePriceScheduleRule {
    @Override
    public List<String> check(StandalonePriceSchedule item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
