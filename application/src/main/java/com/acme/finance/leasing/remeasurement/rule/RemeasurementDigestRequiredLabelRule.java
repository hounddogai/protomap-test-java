package com.acme.finance.leasing.remeasurement.rule;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementDigestRequiredLabelRule(String message) implements RemeasurementDigestRule {
    @Override
    public List<String> check(RemeasurementDigest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
