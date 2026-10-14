package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;

public record ValidationSegmentRequiredCategoryRule(String message) implements ValidationSegmentRule {
    @Override
    public List<String> check(ValidationSegment item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
