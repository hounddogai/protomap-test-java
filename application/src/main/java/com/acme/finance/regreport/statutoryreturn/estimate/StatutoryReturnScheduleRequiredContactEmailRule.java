package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnScheduleRequiredContactEmailRule(String message) implements StatutoryReturnScheduleRule {
    @Override
    public List<String> check(StatutoryReturnSchedule item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
