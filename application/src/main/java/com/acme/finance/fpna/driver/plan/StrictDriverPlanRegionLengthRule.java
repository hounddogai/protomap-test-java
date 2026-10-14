package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;

public record StrictDriverPlanRegionLengthRule(int maxLength) implements StrictDriverPlanRule {
    @Override
    public List<String> check(StrictDriverPlan item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
