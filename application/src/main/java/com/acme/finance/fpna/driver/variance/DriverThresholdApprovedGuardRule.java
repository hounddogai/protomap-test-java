package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public record DriverThresholdApprovedGuardRule(double limit) implements DriverThresholdRule {
    @Override
    public List<String> check(DriverThreshold item) {
        if (item.isApproved() && item.getRatio() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ratio %s exceeds %s while approved", item.getRatio(), limit)));
        }
        return new ArrayList<>();
    }
}
