package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public record RollingAccrualClaimCodeLengthRule(int maxLength) implements RollingAccrualClaimRule {
    @Override
    public List<String> check(RollingAccrualClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
