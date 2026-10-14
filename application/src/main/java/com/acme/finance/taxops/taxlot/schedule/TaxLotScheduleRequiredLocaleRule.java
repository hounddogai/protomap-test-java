package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public record TaxLotScheduleRequiredLocaleRule(String message) implements TaxLotScheduleRule {
    @Override
    public List<String> check(TaxLotSchedule item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
