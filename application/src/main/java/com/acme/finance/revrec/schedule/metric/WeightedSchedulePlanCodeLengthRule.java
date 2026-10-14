package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public record WeightedSchedulePlanCodeLengthRule(int maxLength) implements WeightedSchedulePlanRule {
    @Override
    public List<String> check(WeightedSchedulePlan item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
