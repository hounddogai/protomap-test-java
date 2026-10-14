package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public record RollingValidationSegmentLabelLengthRule(int maxLength) implements RollingValidationSegmentRule {
    @Override
    public List<String> check(RollingValidationSegment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
