package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a bank statement agreement. */
public record BankStatementAgreementValidator(List<BankStatementAgreementRule> rules) {
    public List<String> validate(BankStatementAgreement item) {
        List<String> problems = new ArrayList<>();
        for (BankStatementAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BankStatementAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BankStatementAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BankStatementAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
