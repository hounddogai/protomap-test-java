package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementReviewFxRateRangeRule(
        double min,
        double max) implements FallbackBankStatementReviewRule {
    @Override
    public List<String> check(FallbackBankStatementReview item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
