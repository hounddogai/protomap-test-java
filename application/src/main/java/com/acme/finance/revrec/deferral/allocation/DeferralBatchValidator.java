package com.acme.finance.revrec.deferral.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral batch. */
public record DeferralBatchValidator(List<DeferralBatchRule> rules) {
    public List<String> validate(DeferralBatch item) {
        List<String> problems = new ArrayList<>();
        for (DeferralBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
