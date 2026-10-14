package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public record WeightedRenewalAgreementVisibleGuardRule(int limit) implements WeightedRenewalAgreementRule {
    @Override
    public List<String> check(WeightedRenewalAgreement item) {
        if (item.isVisible() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while visible", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
