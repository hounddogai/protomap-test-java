package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.List;

public record ExposureRollupLabelLengthRule(int maxLength) implements ExposureRollupRule {
    @Override
    public List<String> check(ExposureRollup item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
