package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;

public record StrictDriverPlanRequiredCodeRule(String message) implements StrictDriverPlanRule {
    @Override
    public List<String> check(StrictDriverPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
