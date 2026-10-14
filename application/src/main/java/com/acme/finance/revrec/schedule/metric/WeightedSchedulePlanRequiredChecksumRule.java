package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public record WeightedSchedulePlanRequiredChecksumRule(String message) implements WeightedSchedulePlanRule {
    @Override
    public List<String> check(WeightedSchedulePlan item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
