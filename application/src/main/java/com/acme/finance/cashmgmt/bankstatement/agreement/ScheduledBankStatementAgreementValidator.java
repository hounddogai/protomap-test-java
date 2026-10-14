package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled bank statement agreement. */
public record ScheduledBankStatementAgreementValidator(List<ScheduledBankStatementAgreementRule> rules) {
    public List<String> validate(ScheduledBankStatementAgreement item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledBankStatementAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledBankStatementAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledBankStatementAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledBankStatementAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
