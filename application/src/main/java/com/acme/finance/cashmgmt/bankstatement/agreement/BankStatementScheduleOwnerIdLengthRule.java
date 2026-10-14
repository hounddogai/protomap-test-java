package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public record BankStatementScheduleOwnerIdLengthRule(int maxLength) implements BankStatementScheduleRule {
    @Override
    public List<String> check(BankStatementSchedule item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
