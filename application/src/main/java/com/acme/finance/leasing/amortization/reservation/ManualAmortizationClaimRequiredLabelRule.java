package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record ManualAmortizationClaimRequiredLabelRule(String message) implements ManualAmortizationClaimRule {
    @Override
    public List<String> check(ManualAmortizationClaim item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
