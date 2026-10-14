package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.List;

public record VarianceScheduleTitleLengthRule(int maxLength) implements VarianceScheduleRule {
    @Override
    public List<String> check(VarianceSchedule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
