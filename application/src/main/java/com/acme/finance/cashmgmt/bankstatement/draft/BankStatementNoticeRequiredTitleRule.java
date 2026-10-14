package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;

public record BankStatementNoticeRequiredTitleRule(String message) implements BankStatementNoticeRule {
    @Override
    public List<String> check(BankStatementNotice item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
