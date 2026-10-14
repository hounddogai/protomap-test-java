package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementOverrideRequiredTitleRule(String message) implements RemeasurementOverrideRule {
    @Override
    public List<String> check(RemeasurementOverride item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
