package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;

public record RegionalBankStatementQuotaAmountRangeRule(
        double min,
        double max) implements RegionalBankStatementQuotaRule {
    @Override
    public List<String> check(RegionalBankStatementQuota item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
