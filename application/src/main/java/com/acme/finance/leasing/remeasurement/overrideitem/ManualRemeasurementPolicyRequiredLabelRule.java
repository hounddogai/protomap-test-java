package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualRemeasurementPolicyRequiredLabelRule(String message) implements ManualRemeasurementPolicyRule {
    @Override
    public List<String> check(ManualRemeasurementPolicy item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
