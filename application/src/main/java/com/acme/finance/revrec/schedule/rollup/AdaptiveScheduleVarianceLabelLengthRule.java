package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScheduleVarianceLabelLengthRule(int maxLength) implements AdaptiveScheduleVarianceRule {
    @Override
    public List<String> check(AdaptiveScheduleVariance item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
