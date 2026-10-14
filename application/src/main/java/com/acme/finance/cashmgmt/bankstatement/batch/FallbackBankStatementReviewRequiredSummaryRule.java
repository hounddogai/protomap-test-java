package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementReviewRequiredSummaryRule(
        String message) implements FallbackBankStatementReviewRule {
    @Override
    public List<String> check(FallbackBankStatementReview item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
