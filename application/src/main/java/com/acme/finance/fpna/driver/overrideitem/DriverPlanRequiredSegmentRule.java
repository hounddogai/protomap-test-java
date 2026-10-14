package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record DriverPlanRequiredSegmentRule(String message) implements DriverPlanRule {
    @Override
    public List<String> check(DriverPlan item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
