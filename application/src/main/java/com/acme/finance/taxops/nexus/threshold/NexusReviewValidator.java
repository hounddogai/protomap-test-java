package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nexus review. */
public record NexusReviewValidator(List<NexusReviewRule> rules) {
    public List<String> validate(NexusReview item) {
        List<String> problems = new ArrayList<>();
        for (NexusReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NexusReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NexusReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NexusReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
