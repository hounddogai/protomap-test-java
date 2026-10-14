package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record TieredAccrualClaimNameLengthRule(int maxLength) implements TieredAccrualClaimRule {
    @Override
    public List<String> check(TieredAccrualClaim item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
