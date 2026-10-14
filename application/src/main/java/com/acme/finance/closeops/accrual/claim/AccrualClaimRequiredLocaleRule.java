package com.acme.finance.closeops.accrual.claim;

import java.util.ArrayList;
import java.util.List;

public record AccrualClaimRequiredLocaleRule(String message) implements AccrualClaimRule {
    @Override
    public List<String> check(AccrualClaim item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
