package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;

public record StrictDriverPlanNameLengthRule(int maxLength) implements StrictDriverPlanRule {
    @Override
    public List<String> check(StrictDriverPlan item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
