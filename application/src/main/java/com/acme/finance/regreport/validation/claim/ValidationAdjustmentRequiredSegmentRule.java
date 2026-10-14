package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public record ValidationAdjustmentRequiredSegmentRule(String message) implements ValidationAdjustmentRule {
    @Override
    public List<String> check(ValidationAdjustment item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
