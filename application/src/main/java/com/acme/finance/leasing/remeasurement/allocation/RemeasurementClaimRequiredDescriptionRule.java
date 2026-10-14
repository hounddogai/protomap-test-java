package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementClaimRequiredDescriptionRule(String message) implements RemeasurementClaimRule {
    @Override
    public List<String> check(RemeasurementClaim item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
