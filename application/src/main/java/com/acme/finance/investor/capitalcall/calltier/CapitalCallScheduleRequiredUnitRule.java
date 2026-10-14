package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallScheduleRequiredUnitRule(String message) implements CapitalCallScheduleRule {
    @Override
    public List<String> check(CapitalCallSchedule item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
