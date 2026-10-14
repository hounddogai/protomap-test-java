package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.List;

public record VarianceScheduleCodeLengthRule(int maxLength) implements VarianceScheduleRule {
    @Override
    public List<String> check(VarianceSchedule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
