package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public record BankStatementReviewCodeLengthRule(int maxLength) implements BankStatementReviewRule {
    @Override
    public List<String> check(BankStatementReview item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
