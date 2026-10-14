package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient bank statement profile. */
public record LenientBankStatementProfileValidator(List<LenientBankStatementProfileRule> rules) {
    public List<String> validate(LenientBankStatementProfile item) {
        List<String> problems = new ArrayList<>();
        for (LenientBankStatementProfileRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(LenientBankStatementProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientBankStatementProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientBankStatementProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
