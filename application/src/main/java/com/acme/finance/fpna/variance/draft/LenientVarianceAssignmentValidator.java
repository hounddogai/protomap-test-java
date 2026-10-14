package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient variance assignment. */
public record LenientVarianceAssignmentValidator(List<LenientVarianceAssignmentRule> rules) {
    public List<String> validate(LenientVarianceAssignment item) {
        List<String> problems = new ArrayList<>();
        for (LenientVarianceAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientVarianceAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientVarianceAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientVarianceAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
