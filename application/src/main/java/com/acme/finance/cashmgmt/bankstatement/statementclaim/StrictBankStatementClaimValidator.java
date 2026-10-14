package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict bank statement claim. */
public record StrictBankStatementClaimValidator(List<StrictBankStatementClaimRule> rules) {
    public List<String> validate(StrictBankStatementClaim item) {
        List<String> problems = new ArrayList<>();
        for (StrictBankStatementClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictBankStatementClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictBankStatementClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictBankStatementClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
