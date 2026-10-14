package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback bank statement request. */
public record FallbackBankStatementRequestValidator(List<FallbackBankStatementRequestRule> rules) {
    public List<String> validate(FallbackBankStatementRequest item) {
        List<String> problems = new ArrayList<>();
        for (FallbackBankStatementRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackBankStatementRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackBankStatementRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackBankStatementRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
