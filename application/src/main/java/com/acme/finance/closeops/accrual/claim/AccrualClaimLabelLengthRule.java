package com.acme.finance.closeops.accrual.claim;

import java.util.ArrayList;
import java.util.List;

public record AccrualClaimLabelLengthRule(int maxLength) implements AccrualClaimRule {
    @Override
    public List<String> check(AccrualClaim item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
