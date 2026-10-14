package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy schedule manifest. */
public record LegacyScheduleManifestValidator(List<LegacyScheduleManifestRule> rules) {
    public List<String> validate(LegacyScheduleManifest item) {
        List<String> problems = new ArrayList<>();
        for (LegacyScheduleManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyScheduleManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyScheduleManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyScheduleManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
