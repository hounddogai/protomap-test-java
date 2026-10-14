package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSchedulePolicyRequiredLabelRule(String message) implements AdaptiveSchedulePolicyRule {
    @Override
    public List<String> check(AdaptiveSchedulePolicy item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
