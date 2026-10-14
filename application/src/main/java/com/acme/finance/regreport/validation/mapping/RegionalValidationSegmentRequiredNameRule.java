package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalValidationSegmentRequiredNameRule(String message) implements RegionalValidationSegmentRule {
    @Override
    public List<String> check(RegionalValidationSegment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
