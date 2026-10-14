package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback bank statement draft. */
public record FallbackBankStatementDraftValidator(List<FallbackBankStatementDraftRule> rules) {
    public List<String> validate(FallbackBankStatementDraft item) {
        List<String> problems = new ArrayList<>();
        for (FallbackBankStatementDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackBankStatementDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackBankStatementDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackBankStatementDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
