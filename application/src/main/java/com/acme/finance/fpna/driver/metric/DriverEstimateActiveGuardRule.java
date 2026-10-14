package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public record DriverEstimateActiveGuardRule(double limit) implements DriverEstimateRule {
    @Override
    public List<String> check(DriverEstimate item) {
        if (item.isActive() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while active", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
