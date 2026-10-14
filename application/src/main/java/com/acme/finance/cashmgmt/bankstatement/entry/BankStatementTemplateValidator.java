package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a bank statement template. */
public record BankStatementTemplateValidator(List<BankStatementTemplateRule> rules) {
    public List<String> validate(BankStatementTemplate item) {
        List<String> problems = new ArrayList<>();
        for (BankStatementTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BankStatementTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BankStatementTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BankStatementTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
