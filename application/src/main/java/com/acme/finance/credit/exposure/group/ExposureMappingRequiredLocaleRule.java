package com.acme.finance.credit.exposure.group;

import java.util.ArrayList;
import java.util.List;

public record ExposureMappingRequiredLocaleRule(String message) implements ExposureMappingRule {
    @Override
    public List<String> check(ExposureMapping item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
