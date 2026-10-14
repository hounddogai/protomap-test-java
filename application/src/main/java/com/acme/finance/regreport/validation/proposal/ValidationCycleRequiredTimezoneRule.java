package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;

public record ValidationCycleRequiredTimezoneRule(String message) implements ValidationCycleRule {
    @Override
    public List<String> check(ValidationCycle item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
