package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy plan version draft. */
public record LegacyPlanVersionDraftValidator(List<LegacyPlanVersionDraftRule> rules) {
    public List<String> validate(LegacyPlanVersionDraft item) {
        List<String> problems = new ArrayList<>();
        for (LegacyPlanVersionDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyPlanVersionDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyPlanVersionDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyPlanVersionDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
