package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped bank statement digest. */
public record CappedBankStatementDigestValidator(List<CappedBankStatementDigestRule> rules) {
    public List<String> validate(CappedBankStatementDigest item) {
        List<String> problems = new ArrayList<>();
        for (CappedBankStatementDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedBankStatementDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedBankStatementDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedBankStatementDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
