package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public record LenientAmortizationClaimRequiredNotesRule(String message) implements LenientAmortizationClaimRule {
    @Override
    public List<String> check(LenientAmortizationClaim item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
