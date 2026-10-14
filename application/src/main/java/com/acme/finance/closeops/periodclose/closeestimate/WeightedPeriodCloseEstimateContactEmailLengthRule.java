package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public record WeightedPeriodCloseEstimateContactEmailLengthRule(
        int maxLength) implements WeightedPeriodCloseEstimateRule {
    @Override
    public List<String> check(WeightedPeriodCloseEstimate item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
