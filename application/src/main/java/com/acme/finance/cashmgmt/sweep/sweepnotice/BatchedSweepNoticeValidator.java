package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched sweep notice. */
public record BatchedSweepNoticeValidator(List<BatchedSweepNoticeRule> rules) {
    public List<String> validate(BatchedSweepNotice item) {
        List<String> problems = new ArrayList<>();
        for (BatchedSweepNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedSweepNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedSweepNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedSweepNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
