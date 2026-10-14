package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a commitment audit. */
public record CommitmentAuditValidator(List<CommitmentAuditRule> rules) {
    public List<String> validate(CommitmentAudit item) {
        List<String> problems = new ArrayList<>();
        for (CommitmentAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CommitmentAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CommitmentAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CommitmentAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
