package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a plan version draft. */
public record PlanVersionDraftValidator(List<PlanVersionDraftRule> rules) {
    public List<String> validate(PlanVersionDraft item) {
        List<String> problems = new ArrayList<>();
        for (PlanVersionDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PlanVersionDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PlanVersionDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PlanVersionDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
