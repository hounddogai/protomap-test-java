package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScheduleVarianceRequiredCodeRule(String message) implements AdaptiveScheduleVarianceRule {
    @Override
    public List<String> check(AdaptiveScheduleVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
