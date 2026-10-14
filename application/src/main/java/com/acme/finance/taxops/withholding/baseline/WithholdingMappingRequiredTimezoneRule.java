package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;

public record WithholdingMappingRequiredTimezoneRule(String message) implements WithholdingMappingRule {
    @Override
    public List<String> check(WithholdingMapping item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
