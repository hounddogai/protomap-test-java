package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive bank statement record. */
public record AdaptiveBankStatementRecordValidator(List<AdaptiveBankStatementRecordRule> rules) {
    public List<String> validate(AdaptiveBankStatementRecord item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveBankStatementRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveBankStatementRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveBankStatementRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveBankStatementRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
