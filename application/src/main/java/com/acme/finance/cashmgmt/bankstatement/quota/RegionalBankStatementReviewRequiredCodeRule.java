package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;

public record RegionalBankStatementReviewRequiredCodeRule(String message) implements RegionalBankStatementReviewRule {
    @Override
    public List<String> check(RegionalBankStatementReview item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
