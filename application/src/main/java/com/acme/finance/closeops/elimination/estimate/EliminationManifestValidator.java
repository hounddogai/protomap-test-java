package com.acme.finance.closeops.elimination.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination manifest. */
public record EliminationManifestValidator(List<EliminationManifestRule> rules) {
    public List<String> validate(EliminationManifest item) {
        List<String> problems = new ArrayList<>();
        for (EliminationManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
