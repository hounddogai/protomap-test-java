package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSchedulePlanRequiredNameRule(String message) implements AdaptiveSchedulePlanRule {
    @Override
    public List<String> check(AdaptiveSchedulePlan item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
