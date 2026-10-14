package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy plan version rollup. */
public record LegacyPlanVersionRollupValidator(List<LegacyPlanVersionRollupRule> rules) {
    public List<String> validate(LegacyPlanVersionRollup item) {
        List<String> problems = new ArrayList<>();
        for (LegacyPlanVersionRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyPlanVersionRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyPlanVersionRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyPlanVersionRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
