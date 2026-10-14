package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementReviewSummaryLengthRule(int maxLength) implements FallbackBankStatementReviewRule {
    @Override
    public List<String> check(FallbackBankStatementReview item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
