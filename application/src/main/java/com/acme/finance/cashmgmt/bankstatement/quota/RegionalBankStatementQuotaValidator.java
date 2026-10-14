package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional bank statement quota. */
public record RegionalBankStatementQuotaValidator(List<RegionalBankStatementQuotaRule> rules) {
    public List<String> validate(RegionalBankStatementQuota item) {
        List<String> problems = new ArrayList<>();
        for (RegionalBankStatementQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalBankStatementQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalBankStatementQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalBankStatementQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
