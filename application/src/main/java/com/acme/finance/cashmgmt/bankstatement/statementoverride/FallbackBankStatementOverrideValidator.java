package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback bank statement override. */
public record FallbackBankStatementOverrideValidator(List<FallbackBankStatementOverrideRule> rules) {
    public List<String> validate(FallbackBankStatementOverride item) {
        List<String> problems = new ArrayList<>();
        for (FallbackBankStatementOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackBankStatementOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackBankStatementOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackBankStatementOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
