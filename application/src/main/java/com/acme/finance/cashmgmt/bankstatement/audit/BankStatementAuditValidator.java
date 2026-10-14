package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a bank statement audit. */
public record BankStatementAuditValidator(List<BankStatementAuditRule> rules) {
    public List<String> validate(BankStatementAudit item) {
        List<String> problems = new ArrayList<>();
        for (BankStatementAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BankStatementAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BankStatementAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BankStatementAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
