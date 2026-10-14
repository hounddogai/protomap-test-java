package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public record LenientAmortizationClaimNotesLengthRule(int maxLength) implements LenientAmortizationClaimRule {
    @Override
    public List<String> check(LenientAmortizationClaim item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
