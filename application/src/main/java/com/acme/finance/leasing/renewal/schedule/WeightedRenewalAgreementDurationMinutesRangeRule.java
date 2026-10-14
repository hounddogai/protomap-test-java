package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public record WeightedRenewalAgreementDurationMinutesRangeRule(
        int min,
        int max) implements WeightedRenewalAgreementRule {
    @Override
    public List<String> check(WeightedRenewalAgreement item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
