package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback bank statement review. */
public record FallbackBankStatementReviewValidator(List<FallbackBankStatementReviewRule> rules) {
    public List<String> validate(FallbackBankStatementReview item) {
        List<String> problems = new ArrayList<>();
        for (FallbackBankStatementReviewRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(FallbackBankStatementReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackBankStatementReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackBankStatementReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
