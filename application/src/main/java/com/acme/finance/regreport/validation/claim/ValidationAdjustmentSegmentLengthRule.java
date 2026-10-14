package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public record ValidationAdjustmentSegmentLengthRule(int maxLength) implements ValidationAdjustmentRule {
    @Override
    public List<String> check(ValidationAdjustment item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
