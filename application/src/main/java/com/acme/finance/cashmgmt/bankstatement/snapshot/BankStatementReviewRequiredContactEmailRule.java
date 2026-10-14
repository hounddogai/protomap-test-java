package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public record BankStatementReviewRequiredContactEmailRule(String message) implements BankStatementReviewRule {
    @Override
    public List<String> check(BankStatementReview item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
