package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackExposureMappingRequiredLabelRule(String message) implements FallbackExposureMappingRule {
    @Override
    public List<String> check(FallbackExposureMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
