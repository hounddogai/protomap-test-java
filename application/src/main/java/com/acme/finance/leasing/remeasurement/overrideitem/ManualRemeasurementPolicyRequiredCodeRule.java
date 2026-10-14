package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualRemeasurementPolicyRequiredCodeRule(String message) implements ManualRemeasurementPolicyRule {
    @Override
    public List<String> check(ManualRemeasurementPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
