package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public record BankStatementScheduleReviewerLengthRule(int maxLength) implements BankStatementScheduleRule {
    @Override
    public List<String> check(BankStatementSchedule item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
