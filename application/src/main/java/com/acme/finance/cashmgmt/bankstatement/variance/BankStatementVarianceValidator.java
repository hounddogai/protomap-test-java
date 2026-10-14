package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a bank statement variance. */
public record BankStatementVarianceValidator(List<BankStatementVarianceRule> rules) {
    public List<String> validate(BankStatementVariance item) {
        List<String> problems = new ArrayList<>();
        for (BankStatementVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BankStatementVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BankStatementVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BankStatementVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
