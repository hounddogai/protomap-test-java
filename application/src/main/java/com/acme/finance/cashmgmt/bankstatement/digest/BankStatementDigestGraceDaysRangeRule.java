package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.List;

public record BankStatementDigestGraceDaysRangeRule(int min, int max) implements BankStatementDigestRule {
    @Override
    public List<String> check(BankStatementDigest item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
