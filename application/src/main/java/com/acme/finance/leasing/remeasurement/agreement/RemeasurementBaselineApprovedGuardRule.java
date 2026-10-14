package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementBaselineApprovedGuardRule(double limit) implements RemeasurementBaselineRule {
    @Override
    public List<String> check(RemeasurementBaseline item) {
        if (item.isApproved() && item.getInterestRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("interest rate %s exceeds %s while approved", item.getInterestRate(), limit)));
        }
        return new ArrayList<>();
    }
}
