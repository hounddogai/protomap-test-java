package com.acme.finance.fpna.headcountplan.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan manifest. */
public record HeadcountPlanManifestValidator(List<HeadcountPlanManifestRule> rules) {
    public List<String> validate(HeadcountPlanManifest item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
