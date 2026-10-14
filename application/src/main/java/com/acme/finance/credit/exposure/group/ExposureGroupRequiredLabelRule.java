package com.acme.finance.credit.exposure.group;

import java.util.ArrayList;
import java.util.List;

public record ExposureGroupRequiredLabelRule(String message) implements ExposureGroupRule {
    @Override
    public List<String> check(ExposureGroup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
