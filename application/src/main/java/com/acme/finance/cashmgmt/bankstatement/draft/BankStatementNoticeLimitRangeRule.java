package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;

public record BankStatementNoticeLimitRangeRule(int min, int max) implements BankStatementNoticeRule {
    @Override
    public List<String> check(BankStatementNotice item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
