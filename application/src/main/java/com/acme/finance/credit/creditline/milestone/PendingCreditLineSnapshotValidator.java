package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending credit line snapshot. */
public record PendingCreditLineSnapshotValidator(List<PendingCreditLineSnapshotRule> rules) {
    public List<String> validate(PendingCreditLineSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (PendingCreditLineSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingCreditLineSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingCreditLineSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingCreditLineSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
