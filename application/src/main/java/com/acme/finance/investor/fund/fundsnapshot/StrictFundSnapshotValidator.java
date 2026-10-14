package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict fund snapshot. */
public record StrictFundSnapshotValidator(List<StrictFundSnapshotRule> rules) {
    public List<String> validate(StrictFundSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (StrictFundSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictFundSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictFundSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictFundSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
