package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual bank statement rollup. */
public record ManualBankStatementRollupValidator(List<ManualBankStatementRollupRule> rules) {
    public List<String> validate(ManualBankStatementRollup item) {
        List<String> problems = new ArrayList<>();
        for (ManualBankStatementRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualBankStatementRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualBankStatementRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualBankStatementRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
