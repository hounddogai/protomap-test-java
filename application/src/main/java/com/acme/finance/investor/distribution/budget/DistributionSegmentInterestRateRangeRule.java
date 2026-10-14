package com.acme.finance.investor.distribution.budget;

import java.util.ArrayList;
import java.util.List;

public record DistributionSegmentInterestRateRangeRule(double min, double max) implements DistributionSegmentRule {
    @Override
    public List<String> check(DistributionSegment item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
