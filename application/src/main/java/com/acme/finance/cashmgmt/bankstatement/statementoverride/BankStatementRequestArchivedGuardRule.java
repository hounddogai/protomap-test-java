package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public record BankStatementRequestArchivedGuardRule(int limit) implements BankStatementRequestRule {
    @Override
    public List<String> check(BankStatementRequest item) {
        if (item.isArchived() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while archived", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
