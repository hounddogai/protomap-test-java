package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record ManualAmortizationClaimApprovalLimitRangeRule(
        double min,
        double max) implements ManualAmortizationClaimRule {
    @Override
    public List<String> check(ManualAmortizationClaim item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
