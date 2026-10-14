package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling variance draft. */
public record RollingVarianceDraftValidator(List<RollingVarianceDraftRule> rules) {
    public List<String> validate(RollingVarianceDraft item) {
        List<String> problems = new ArrayList<>();
        for (RollingVarianceDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingVarianceDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingVarianceDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingVarianceDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
