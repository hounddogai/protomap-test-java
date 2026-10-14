package com.acme.finance.regreport.validation.segment;

import java.util.ArrayList;
import java.util.List;

public record ValidationBaselineLabelLengthRule(int maxLength) implements ValidationBaselineRule {
    @Override
    public List<String> check(ValidationBaseline item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
