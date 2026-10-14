package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnScheduleRequiredNameRule(String message) implements StatutoryReturnScheduleRule {
    @Override
    public List<String> check(StatutoryReturnSchedule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
