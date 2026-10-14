package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive bank statement claim. */
public record AdaptiveBankStatementClaimValidator(List<AdaptiveBankStatementClaimRule> rules) {
    public List<String> validate(AdaptiveBankStatementClaim item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveBankStatementClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveBankStatementClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveBankStatementClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveBankStatementClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
