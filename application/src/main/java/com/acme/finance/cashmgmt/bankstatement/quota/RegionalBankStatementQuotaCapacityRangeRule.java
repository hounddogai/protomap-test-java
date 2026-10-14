package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;

public record RegionalBankStatementQuotaCapacityRangeRule(int min, int max) implements RegionalBankStatementQuotaRule {
    @Override
    public List<String> check(RegionalBankStatementQuota item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
