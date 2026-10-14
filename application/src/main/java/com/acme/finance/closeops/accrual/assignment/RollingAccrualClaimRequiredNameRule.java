package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public record RollingAccrualClaimRequiredNameRule(String message) implements RollingAccrualClaimRule {
    @Override
    public List<String> check(RollingAccrualClaim item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
