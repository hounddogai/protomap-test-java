package com.acme.finance.leasing.remeasurement.rule;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementDigestRequiredCodeRule(String message) implements RemeasurementDigestRule {
    @Override
    public List<String> check(RemeasurementDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
