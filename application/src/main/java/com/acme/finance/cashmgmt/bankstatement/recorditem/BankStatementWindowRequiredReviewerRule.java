package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.ArrayList;
import java.util.List;

public record BankStatementWindowRequiredReviewerRule(String message) implements BankStatementWindowRule {
    @Override
    public List<String> check(BankStatementWindow item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
