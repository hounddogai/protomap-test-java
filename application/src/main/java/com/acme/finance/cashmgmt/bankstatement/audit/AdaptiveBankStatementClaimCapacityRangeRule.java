package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveBankStatementClaimCapacityRangeRule(int min, int max) implements AdaptiveBankStatementClaimRule {
    @Override
    public List<String> check(AdaptiveBankStatementClaim item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
