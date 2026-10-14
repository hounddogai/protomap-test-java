package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredValidationSegmentRequiredNameRule(String message) implements TieredValidationSegmentRule {
    @Override
    public List<String> check(TieredValidationSegment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
